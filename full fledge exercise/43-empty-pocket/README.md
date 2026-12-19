# 43 · Empty pocket

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. A new savings pocket requires an initial deposit. Permit zero at creation while continuing to reject negatives.
2. Empty payments create a journal row. Reject zero and negative amounts with 400 without recording anything.
3. Opening a funded pocket increases available money. Move the initial funds out of the wallet.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open pockets, open Trip with 0, then try Debt with −1. Refresh after each write.
2. Open payments and submit 0 cents to Ben with reference zero.
3. Open pockets, open Rent with 200 and check the wallet via payments. Refresh after each write.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
