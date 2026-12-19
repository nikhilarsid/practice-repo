# 29 · Payee spending

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. Two payments to the same payee show only the last amount. Display the lifetime amount paid through that entry.
2. A deposit replaces the receiver’s prior funds. Preserve the combined balance of both wallets.
3. A payment receipt shows the beneficiary as the payer. Both the saved movement and the response must preserve direction.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open payees, save ben, then pay 30 and 40. Refresh after each write.
2. Send 350 cents to ben. Switch to Ben and click Refresh on payments to check the wallet.
3. Send 30 cents to cy using reference ride and inspect the returned sender and recipient.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
