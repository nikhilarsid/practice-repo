# 40 · Filed edits

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. The amount of a filed claim can still be edited. Allow amendments only during OPEN.
2. A saved uppercase email fails to sign in. Treat email case and outer spaces as insignificant.
3. Revising a claim from 50 to 80 produces 130. The request carries the complete replacement amount.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open claims, open F with 50, submit it and try an amendment to 80. Refresh after each write.
2. Sign out. Replace the email with ANA@lab.test and sign back in using the demo password.
3. Open claims, open M with 50 and amend to 80 twice. Refresh after each write.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
