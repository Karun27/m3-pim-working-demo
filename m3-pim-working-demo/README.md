# M3 to PIM Working Demo

This is a runnable Spring Boot demo for the M3 to PIM API modernization flow.

It demonstrates:

- Create a product/pricing batch
- Send product/pricing chunks
- Stage inbound records in H2 database
- Submit the batch for async processing
- Validate product and pricing records
- View batch status
- View failed records/errors

## Run

```bash
mvn spring-boot:run
```

Application starts at:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

H2 Console:

```text
http://localhost:8080/h2-console
```

H2 JDBC URL:

```text
jdbc:h2:mem:m3pimdb
```

Username:

```text
sa
```

Password is blank.

## Demo Steps

### 1. Create Batch

```bash
curl -X POST http://localhost:8080/api/v1/m3/product-pricing/batches \
  -H "Content-Type: application/json" \
  -d @sample-payloads/01-create-batch.json
```

Copy the `batchId` from the response.

### 2. Send Chunk

Replace `<BATCH_ID>`.

```bash
curl -X POST http://localhost:8080/api/v1/m3/product-pricing/batches/<BATCH_ID>/chunks \
  -H "Content-Type: application/json" \
  -d @sample-payloads/02-send-chunk.json
```

### 3. Submit Batch

```bash
curl -X POST http://localhost:8080/api/v1/m3/product-pricing/batches/<BATCH_ID>/submit
```

### 4. Check Status

```bash
curl http://localhost:8080/api/v1/m3/product-pricing/batches/<BATCH_ID>/status
```

Expected status:

```text
COMPLETED_WITH_ERRORS
```

Because the sample payload intentionally includes one negative `SALES_PRICE_USD`.

### 5. Check Errors

```bash
curl http://localhost:8080/api/v1/m3/product-pricing/batches/<BATCH_ID>/errors
```

You should see the failed pricing record.

## Demo Story

Use this sequence when presenting:

1. M3 creates a batch.
2. M3 sends records in chunks instead of one huge payload.
3. PIM API accepts quickly and stores data in staging.
4. M3 submits the batch.
5. Async worker validates product/pricing records.
6. Good records are marked `PROCESSED`.
7. Bad records are marked `FAILED` and visible through the errors API.

## API Endpoints

```text
POST /api/v1/m3/product-pricing/batches
POST /api/v1/m3/product-pricing/batches/{batchId}/chunks
POST /api/v1/m3/product-pricing/batches/{batchId}/submit
GET  /api/v1/m3/product-pricing/batches/{batchId}/status
GET  /api/v1/m3/product-pricing/batches/{batchId}/errors
```

## Notes for Real Implementation

For production:

- Replace H2 with DB2 or enterprise database
- Add OAuth2/API gateway security
- Add idempotency using batchId + chunkNumber
- Add chunk duplicate prevention
- Add retry/reprocess endpoint
- Add integration with real PIM staging tables
- Add Splunk/Grafana dashboards
- Add payload size limits and request compression
