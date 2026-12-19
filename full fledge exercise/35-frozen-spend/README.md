# 35 · Frozen spend

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. Frozen cards accept new spending. Refuse a charge with 409 and preserve the wallet balance.
2. A deposit replaces the receiver’s prior funds. Preserve the combined balance of both wallets.
3. A frozen card remains frozen after thawing. Persist READY and allow the next valid charge.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open cards, open Fuel at 800, freeze it and charge 100. Refresh after each write.
2. Send 350 cents to ben. Switch to Ben and click Refresh on payments to check the wallet.
3. Open cards, open Transit at 300, freeze, thaw and charge 10. Refresh after each write.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
