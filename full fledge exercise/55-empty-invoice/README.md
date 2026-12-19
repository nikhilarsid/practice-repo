# 55 · Empty invoice

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. An invoice with no amount due is accepted. Require a positive opening balance.
2. Empty payments create a journal row. Reject zero and negative amounts with 400 without recording anything.
3. Reference matching changes with capitalization. Return 409 for an existing reference in any case.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open invoices, create INV1 for 0. Refresh after each write.
2. Open payments and submit 0 cents to Ben with reference zero.
3. Open invoices, create Inv7 for 500, then inv7 for 200. Refresh after each write.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
