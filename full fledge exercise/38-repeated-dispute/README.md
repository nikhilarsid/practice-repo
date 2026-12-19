# 38 · Repeated dispute

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. A duplicate open claim is accepted. Only a withdrawn claim frees its reference for reuse.
2. A withdrawn claim can still be filed. Reject all further actions with 409.
3. Reference matching changes with capitalization. Return 409 for an existing reference in any case.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open claims, open A with 80, try a with 30, then withdraw the first row and retry. Refresh after each write.
2. Open claims, open R with 90, withdraw it and submit. Refresh after each write.
3. Open invoices, create Inv7 for 500, then inv7 for 200. Refresh after each write.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
