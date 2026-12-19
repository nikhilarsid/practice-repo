# 28 · Pinned contact

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. Marking a saved payee as a favorite does not survive refresh. Persist FAVORITE.
2. Adding BEN fails although Ben exists. Normalize the wallet ID before lookup and storage.
3. The oldest rows appear first. Sort by date descending then by movement ID descending.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open payees, save ben and click favorite. Refresh after each write.
2. Open payees, save BEN. Refresh after each write.
3. Use January 8 through January 25, 2026. Compare the taxi and book rows.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
