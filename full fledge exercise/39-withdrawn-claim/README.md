# 39 · Withdrawn claim

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. A withdrawn claim can still be filed. Reject all further actions with 409.
2. A former member can sign back in after a staff closure. Reject a fresh login with 401 and keep other users active.
3. Submitting a draft leaves it OPEN after a reload. The recorded state must become FILED.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open claims, open R with 90, withdraw it and submit. Refresh after each write.
2. As Ops archive Cy, sign out and try to log in as Cy.
3. Open claims, open Ticket with 300 and submit. Refresh after each write.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
