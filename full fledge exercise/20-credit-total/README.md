# 20 · Credit total

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. January receipts show only one incoming transfer. Ana should see 900 cents received.
2. A payment on the last day is missing from a statement. Include the closing date.
3. A payment receipt shows the beneficiary as the payer. Both the saved movement and the response must preserve direction.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open Ana’s summary for January 2026 and reconcile received against the statement.
2. Use January 29 through January 31, 2026. Look for meal.
3. Send 30 cents to cy using reference ride and inspect the returned sender and recipient.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
