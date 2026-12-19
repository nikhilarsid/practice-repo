# 01 · Staff routes

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. Members can reach the staff directory and other staff screens. Only staff may read the directory, individual wallets and another wallet’s statement.
2. Ana sees the tea payment between Cy and Ben. Show only movements where the requested wallet is sender or recipient.
3. The closure response looks correct but a fresh lookup still finds the wallet. Keep the row, flag and timestamp, and make active detail return 404.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open staff/wallets as Ana, then repeat as Ops. As Ops, select Ben’s statement. Check the response code as well as the rows.
2. Open Ana’s January statement and inspect the sender and recipient of every row.
3. As Ops archive Cy. Refresh and check whether GET /api/staff/wallets/cy still succeeds.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
