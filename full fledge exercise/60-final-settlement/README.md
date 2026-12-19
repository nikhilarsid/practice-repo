# 60 · Final settlement

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. A fully collected invoice never reaches PAID. Mark it paid and reject further receipts with 409.
2. The oldest rows appear first. Sort by date descending then by movement ID descending.
3. An invoice with no amount due is accepted. Require a positive opening balance.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open invoices, create C for 200, collect 200 then try one more cent. Refresh after each write.
2. Use January 8 through January 25, 2026. Compare the taxi and book rows.
3. Open invoices, create INV1 for 0. Refresh after each write.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
