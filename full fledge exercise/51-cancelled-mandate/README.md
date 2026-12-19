# 51 · Cancelled mandate

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. Cancel followed by resume reactivates an order. All post-cancellation actions must return 409.
2. A former member can sign back in after a staff closure. Reject a fresh login with 401 and keep other users active.
3. Resuming a paused order does not restore ACTIVE. Persist the state across reloads.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open orders, schedule 10 to ben, cancel and resume. Refresh after each write.
2. As Ops archive Cy, sign out and try to log in as Cy.
3. Open orders, schedule 10 to cy, pause and resume. Refresh after each write.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
