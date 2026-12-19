# 14 · Unrelated activity

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. Ana sees the tea payment between Cy and Ben. Show only movements where the requested wallet is sender or recipient.
2. A payment on the last day is missing from a statement. Include the closing date.
3. The summary counts the signed-in member as a contact. Count distinct other wallets in either direction.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open Ana’s January statement and inspect the sender and recipient of every row.
2. Use January 29 through January 31, 2026. Look for meal.
3. Open Ana’s summary for January 2026 and reconcile peers against the statement.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
