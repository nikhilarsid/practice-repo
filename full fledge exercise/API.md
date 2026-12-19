# Harbor API handbook

Use this contract to decide what the application should do. Some starter responses intentionally differ. The base URL is `http://127.0.0.1:8090/api`. Send JSON with `Content-Type: application/json`. All amounts are whole cents. All fixture dates use the ISO calendar.

## Local fixtures

| Wallet ID | Login email | Role | Starting cents |
| --- | --- | --- | ---: |
| ana | ana@lab.test | MEMBER | 10000 |
| ben | ben@lab.test | MEMBER | 10000 |
| cy | cy@lab.test | MEMBER | 10000 |
| ops | ops@lab.test | STAFF | 10000 |

All demo accounts use `harbor-demo`. Only Ben starts with a saved payee, Cy. Opening balances already reflect prior activity. Do not reapply the historical journal at startup.

| Date | From | To | Reference | Cents |
| --- | --- | --- | --- | ---: |
| 2026-01-01 | ana | ben | rent | 1200 |
| 2026-01-06 | cy | ben | tea | 700 |
| 2026-01-10 | ana | ben | book | 300 |
| 2026-01-20 | ben | ana | taxi | 400 |
| 2026-01-31 | ben | ana | meal | 500 |

## Sessions and wallet lifecycle

`POST /session` accepts an email with optional outer spaces and mixed case. Passwords are case-sensitive. The token lasts one hour and belongs to this server process.

```json
{"email":"ana@lab.test","password":"harbor-demo"}
```

A successful login returns 200. Copy the token into the header `Authorization: Bearer <token>` for every other call.

```json
{"type":"Bearer","token":"<token>","role":"MEMBER"}
```

| Method and path | Permission | Expected result |
| --- | --- | --- |
| GET /me | Signed in | 200, the caller’s active wallet |
| GET /staff/wallets | Staff | 200, active wallets in ascending ID order |
| GET /staff/wallets/{id} | Staff | 200, the selected active wallet |
| DELETE /staff/wallets/{id} | Staff | 200, archive another wallet, retain row and record the timestamp |
| GET /staff/wallets/{id}/statement?from=2026-01-01&to=2026-01-31 | Staff | 200, selected wallet’s payments within the inclusive range |

For example, a successful archive of Cy returns a representation like this. A fresh active lookup must then return 404, subsequent sign-in must return 401 and the staff directory must exclude Cy. An operator cannot archive their own wallet (409).

```json
{"id":"cy","email":"cy@lab.test","role":"MEMBER","cents":10000,"archived":true,"archivedAt":"2026-10-01T09:45:00Z"}
```

Role checks apply to the whole staff route family, including requests by a member for their own ID. The personal endpoints determine identity from the signed-in user.

## Payments, statements and summary

`POST /payments` takes the destination wallet ID, a positive amount and a nonblank reference. The authenticated user supplies the debit side. A transfer to the same wallet returns 400. Insufficient funds return 409. Spending the exact remaining amount is valid.

```json
{"to":"ben","cents":350,"reference":"food"}
```

Return 201 with the stored movement. The ID is generated and the posted date is the current UTC date. Within one transaction, debit the sender, credit the recipient and save the movement. An identical retry returns the same movement with 201 and no second debit. Reusing that sender’s reference for a different destination or amount returns 409.

```json
{"id":6,"sender":"ana","recipient":"ben","cents":350,"reference":"food","posted":"2026-12-19"}
```

`GET /statement?from=2026-01-01&to=2026-01-31` returns a JSON array of movements involving the caller. Include both endpoints and both directions. Sort newest first with higher ID first on the same date. An empty period yields an empty array. Staff lookup uses the selected wallet. Bad dates and inverted periods return 400.

`GET /summary?from=2026-01-01&to=2026-01-31` uses the same personal statement. Count each payment once and each distinct other wallet once. A month with no movements has zero in all fields. Ana’s seeded January result is shown below.

```json
{"received":900,"sent":1500,"net":-600,"count":4,"largest":1200,"peers":1}
```

## Member workflows

Use one of the six collections below in place of `{kind}`. Rows belong to the caller. IDs come from the server. Cross-owner, unknown and wrong-collection IDs return 404.

| Request | Response |
| --- | --- |
| GET /{kind} | 200, caller’s rows in ID order |
| POST /{kind} | 201, one new row. Body is a nonblank label and cents |
| POST /{kind}/{id}/{action}?cents=100 | 200, updated row. Omit cents for operations without an amount |

For example, create a pocket with `POST /pockets`.

```json
{"label":"Workshop","cents":250}
```

An example 201 response follows.

```json
{"id":2,"owner":"ana","kind":"pockets","label":"Workshop","state":"OPEN","cents":250}
```

Calling `POST /pockets/2/deposit?cents=50` now leaves 300 in the pocket and 9700 in the wallet. Use the ID returned by your own request.

| Collection | Create | Actions and rules |
| --- | --- | --- |
| payees | Existing other wallet ID, trimmed and lowercased. Start ACTIVE at zero. No duplicate live payees per owner. | favorite sets FAVORITE. pay sends a payment and adds to lifetime spending. remove marks REMOVED and hides the row. A removed contact can be added again as a new entry. |
| cards | Label and limit 1–5000. Start READY. At most two nonclosed cards. | freeze sets FROZEN. thaw restores READY. charge requires READY, sufficient limit and funds. Decrease both by the charge. close sets CLOSED permanently. |
| claims | Positive amount and case-insensitive reference. Start OPEN. A withdrawn reference is reusable. | amend replaces the full amount while OPEN. submit sets FILED. withdraw sets WITHDRAWN permanently. |
| pockets | Nonnegative opening deposit from the wallet. Start OPEN. | deposit and withdraw move positive amounts between balances. Full withdrawal is permitted. close refunds the remainder, zeros the pocket and sets CLOSED permanently. |
| orders | Another active wallet ID and a positive amount. Start ACTIVE. | pause sets PAUSED. resume sets ACTIVE. run requires ACTIVE and pays the saved amount once per click. cancel sets CANCELLED permanently. |
| invoices | Case-insensitive unique reference and positive amount. Start DUE. | collect reduces the remaining amount, moving to PARTIAL or PAID. void is allowed only while DUE. VOID and PAID are terminal. |

Only direct payments, payee payments and order executions create journal movements. Card charges and pocket changes affect wallet availability separately. Claims and invoice receipts track workflow state only. A rejected operation must never partially change a balance or row.

## Error handling

| Status | Meaning | Example body |
| --- | --- | --- |
| 400 | Invalid input, unsupported action or malformed period | `{"error":"invalid date"}` |
| 401 | Missing or rejected authentication | `{"error":"sign in required"}` |
| 403 | Valid member token on a staff endpoint | `{"error":"staff only"}` |
| 404 | Inactive wallet or unavailable entry | `{"error":"wallet unavailable"}` |
| 409 | Duplicate, state conflict or unavailable funds | `{"error":"insufficient balance"}` |

All examples use synthetic local data. This is a training model with intentionally limited business rules, not a deployable banking service.
