# 48 · Drain pocket

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. Withdrawing the full pocket balance is rejected. Permit equality and keep the pocket open at zero.
2. A member with the exact available amount cannot pay. Allow spending the entire balance, then reject further spending.
3. Closing refunds the wallet but the pocket still reports a balance. Set the closed pocket to zero.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open pockets, open Trip with 80, withdraw 80 then try another 1. Refresh after each write.
2. Send 10000 cents to ben, then send 1 cent to cy with a new reference.
3. Open pockets, open Books with 150, close and check the remaining amount. Refresh after each write.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
