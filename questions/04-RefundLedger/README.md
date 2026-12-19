# 04 · Refund Ledger

Order operations · Core

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

Outstanding is the paid amount still held after refunds.

## Ticket

PAY records the first positive payment per ID. REF makes a positive partial refund only if fully covered by that ID. Ignore invalid actions. Return total outstanding and accepted refund count as amount/count.

## Reproduce

From the project root run `java Run.java 04`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `PAY:a:8` | `8/0` |
| `PAY:a:8 REF:a:3` | `5/1` |
| `PAY:a:8 REF:a:8 PAY:a:4` | `0/1` |
| `REF:b:4 PAY:a:5 REF:b:1` | `5/0` |
| `PAY:a:9 REF:a:4 REF:a:6` | `5/1` |
| `PAY:x:6 REF:x:2 PAY:x:8 REF:x:4` | `0/2` |
