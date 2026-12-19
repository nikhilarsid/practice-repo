# 22 · Largest movement

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. The peak transaction tile stays at zero. Return the greatest positive movement or zero for an empty window.
2. The oldest rows appear first. Sort by date descending then by movement ID descending.
3. A member with the exact available amount cannot pay. Allow spending the entire balance, then reject further spending.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open Ana’s summary for January 2026 and reconcile largest against the statement.
2. Use January 8 through January 25, 2026. Compare the taxi and book rows.
3. Send 10000 cents to ben, then send 1 cent to cy with a new reference.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
