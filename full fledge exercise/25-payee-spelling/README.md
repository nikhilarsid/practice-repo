# 25 · Payee spelling

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. Adding BEN fails although Ben exists. Normalize the wallet ID before lookup and storage.
2. A repeat beneficiary appears twice after users resubmit the form. Reject a second active entry for the same destination with 409.
3. A saved uppercase email fails to sign in. Treat email case and outer spaces as insignificant.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. Open payees, save BEN. Refresh after each write.
2. Open payees, save ben twice. Refresh after each write.
3. Sign out. Replace the email with ANA@lab.test and sign back in using the demo password.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
