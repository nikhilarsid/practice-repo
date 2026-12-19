# Harbor · Corrected backends

Each numbered directory is a runnable Maven project. Its README introduces the terms, walks through the reported symptoms and shows the targeted changes. Run `mvn test` from the directory you want to check. Start only one backend at a time on port 8090. The Angular console is shared with the exercise track.


| Round | Additional reports |
| --- | --- |
| [01 · Staff routes](01-staff-routes) | Unrelated activity · Phantom closure |
| [02 · Mixed case login](02-mixed-case-login) | Directory refresh · Operator lockout |
| [03 · Closed session](03-closed-session) | Phantom closure · Mixed case login |
| [04 · Directory refresh](04-directory-refresh) | Staff selection · Closed session |
| [05 · Phantom closure](05-phantom-closure) | Unrelated activity · Staff selection |
| [06 · Operator lockout](06-operator-lockout) | Staff routes · Mixed case login |
| [07 · Zero transfer](07-zero-transfer) | Conflicting retry · Duplicate invoice |
| [08 · Circular payment](08-circular-payment) | Own beneficiary · Self mandate |
| [09 · Conflicting retry](09-conflicting-retry) | Reversed receipt · Duplicate beneficiary |
| [10 · Last cent](10-last-cent) | Drain pocket · Card ceiling |
| [11 · Lost credit](11-lost-credit) | Payee spending · Opening deposit |
| [12 · Reversed receipt](12-reversed-receipt) | Staff selection · Timeline order |
| [13 · Reversed period](13-reversed-period) | Staff selection · Mixed case login |
| [14 · Unrelated activity](14-unrelated-activity) | Closing date · Counterparty count |
| [15 · Opening date](15-opening-date) | Staff selection · Debit total |
| [16 · Closing date](16-closing-date) | Staff selection · Credit total |
| [17 · Timeline order](17-timeline-order) | Reversed receipt · Movement count |
| [18 · Staff selection](18-staff-selection) | Staff routes · Reversed period |
| [19 · Debit total](19-debit-total) | Opening date · Lost credit |
| [20 · Credit total](20-credit-total) | Closing date · Reversed receipt |
| [21 · Counterparty count](21-counterparty-count) | Unrelated activity · Payee spelling |
| [22 · Largest movement](22-largest-movement) | Timeline order · Last cent |
| [23 · Net cash flow](23-net-cash-flow) | Lost credit · Debit total |
| [24 · Movement count](24-movement-count) | Unrelated activity · Timeline order |
| [25 · Payee spelling](25-payee-spelling) | Duplicate beneficiary · Mixed case login |
| [26 · Own beneficiary](26-own-beneficiary) | Circular payment · Pinned contact |
| [27 · Duplicate beneficiary](27-duplicate-beneficiary) | Removed payees · Conflicting retry |
| [28 · Pinned contact](28-pinned-contact) | Payee spelling · Timeline order |
| [29 · Payee spending](29-payee-spending) | Lost credit · Reversed receipt |
| [30 · Removed payees](30-removed-payees) | Pinned contact · Directory refresh |
| [31 · Card ceiling](31-card-ceiling) | Last cent · Extra card |
| [32 · Extra card](32-extra-card) | Closed card · Operator lockout |
| [33 · Closed card](33-closed-card) | Directory refresh · Frozen spend |
| [34 · Thaw card](34-thaw-card) | Mixed case login · Card allowance |
| [35 · Frozen spend](35-frozen-spend) | Lost credit · Thaw card |
| [36 · Card allowance](36-card-allowance) | Last cent · Add savings |
| [37 · Empty dispute](37-empty-dispute) | Zero transfer · Repeated dispute |
| [38 · Repeated dispute](38-repeated-dispute) | Withdrawn claim · Duplicate invoice |
| [39 · Withdrawn claim](39-withdrawn-claim) | Closed session · Filing status |
| [40 · Filed edits](40-filed-edits) | Mixed case login · Amendment total |
| [41 · Amendment total](41-amendment-total) | Remaining invoice · Empty dispute |
| [42 · Filing status](42-filing-status) | Timeline order · Repeated dispute |
| [43 · Empty pocket](43-empty-pocket) | Zero transfer · Opening deposit |
| [44 · Opening deposit](44-opening-deposit) | Lost credit · Add savings |
| [45 · Closed pocket](45-closed-pocket) | Directory refresh · Residual savings |
| [46 · Residual savings](46-residual-savings) | Operator lockout · Opening deposit |
| [47 · Add savings](47-add-savings) | Lost credit · Drain pocket |
| [48 · Drain pocket](48-drain-pocket) | Last cent · Residual savings |
| [49 · Self mandate](49-self-mandate) | Circular payment · Payee spelling |
| [50 · Zero mandate](50-zero-mandate) | Zero transfer · Mandate amount |
| [51 · Cancelled mandate](51-cancelled-mandate) | Closed session · Resume mandate |
| [52 · Resume mandate](52-resume-mandate) | Mixed case login · Paused execution |
| [53 · Paused execution](53-paused-execution) | Lost credit · Cancelled mandate |
| [54 · Mandate amount](54-mandate-amount) | Reversed receipt · Conflicting retry |
| [55 · Empty invoice](55-empty-invoice) | Zero transfer · Duplicate invoice |
| [56 · Duplicate invoice](56-duplicate-invoice) | Mixed case login · Duplicate beneficiary |
| [57 · Voided collection](57-voided-collection) | Directory refresh · Partial void |
| [58 · Partial void](58-partial-void) | Operator lockout · Remaining invoice |
| [59 · Remaining invoice](59-remaining-invoice) | Lost credit · Final settlement |
| [60 · Final settlement](60-final-settlement) | Timeline order · Empty invoice |
