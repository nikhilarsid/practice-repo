# 18 · Staff selection

Harbor Cooperative • Java 21 • Backend maintenance round

A release changed several parts of the wallet application. Investigate these three reports in the same checkout. Preserve working behavior in the rest of the application.

## Reports and acceptance criteria

1. Staff investigating Ben get their own empty statement. Use the selected wallet on the staff endpoint only.
2. Members can reach the staff directory and other staff screens. Only staff may read the directory, individual wallets and another wallet’s statement.
3. A request with the end before the start returns an empty success. Both personal and staff statements must return 400 for malformed or reversed dates.

## Reproduce

Start with a fresh server for each report. Sign in as Ana unless a step names a different identity. Use lower-case wallet IDs except where the report says otherwise. Each test resets its own database.

1. As Ops select Ben’s statement from staff/wallets. Look for tea.
2. Open staff/wallets as Ana, then repeat as Ops. As Ops, select Ben’s statement. Check the response code as well as the rows.
3. On statement set From to 2026-01-08 and To to 2026-01-01. Refresh. Repeat with an invalid calendar date.

## Your task

Run `mvn test` in this directory. Look at [the six acceptance tests](src/test/java/lab/AcceptanceTest.java). Repair the backend under `src/main/java`. Keep the API, fixtures, frontend and tests intact. Avoid hardcoding seeded IDs. Check both success and failure responses, then repeat the request after reloading.

For a browser session run `mvn spring-boot:run` here and follow the [console instructions](../README.md). The [API handbook](../API.md) gives payloads, example responses, fixture values and error codes. The backend restarts with fresh data. Use only local synthetic data.
