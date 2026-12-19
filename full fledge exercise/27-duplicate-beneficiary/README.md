# 27 · Duplicate beneficiary

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. A repeat beneficiary appears twice after users resubmit the form. Reject a second active entry for the same destination with 409.
2. Removed contacts keep appearing. Hide removed rows while retaining their audit record.
3. Changing the amount while reusing a payment reference reports success. Accept an identical retry once and return 409 for changed details.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open payees, save ben twice. Refresh after each write.
2. Open payees, save cy and remove it. Refresh after each write.
3. Send 10 cents to ben with reference retry. Repeat, then change the amount to 12 and send again.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
