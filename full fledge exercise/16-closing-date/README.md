# 16 · Closing date

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. A payment on the last day is missing from a statement. Include the closing date.
2. Staff investigating Ben get their own empty statement. Use the selected wallet on the staff endpoint only.
3. January receipts show only one incoming transfer. Ana should see 900 cents received.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Use January 29 through January 31, 2026. Look for meal.
2. As Ops select Ben’s statement from staff/wallets. Look for tea.
3. Open Ana’s summary for January 2026 and reconcile received against the statement.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
