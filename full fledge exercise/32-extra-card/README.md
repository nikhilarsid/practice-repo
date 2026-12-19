# 32 · Extra card

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. A third active card can be issued. Return 409 once two nonclosed cards exist.
2. Closed cards can be thawed. Closing is terminal and later actions must return 409.
3. A staff member can accidentally close their own wallet. Return 409 and preserve the active session.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open cards, create three cards at 100 cents each. Refresh after each write.
2. Open cards, open Travel at 500, close it and try thaw. Refresh after each write.
3. As Ops try to archive the ops row and refresh the directory.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
