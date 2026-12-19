# 58 · Partial void

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. An invoice can be voided after part of it has been collected. Only DUE invoices can be voided.
2. A staff member can accidentally close their own wallet. Return 409 and preserve the active session.
3. A partial receipt replaces the amount due. Reduce the outstanding total by the collected amount.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open invoices, create P for 90, collect 20 and try void. Refresh after each write.
2. As Ops try to archive the ops row and refresh the directory.
3. Open invoices, create B for 500, collect 120 then try 381. Refresh after each write.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
