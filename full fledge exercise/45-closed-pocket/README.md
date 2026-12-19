# 45 · Closed pocket

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. The deposit action reopens spending on a closed pocket. Reject subsequent actions with 409.
2. Archived wallets remain in the staff list after refresh. Show active records only in ascending ID order.
3. Closing refunds the wallet but the pocket still reports a balance. Set the closed pocket to zero.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open pockets, open Fees with 100, close and try depositing 10. Refresh after each write.
2. As Ops open staff/wallets, archive Cy and refresh the directory.
3. Open pockets, open Books with 150, close and check the remaining amount. Refresh after each write.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
