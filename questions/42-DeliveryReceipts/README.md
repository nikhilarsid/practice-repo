# 42 · Delivery Receipts

Service and storage bugs · Stretch

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

Idempotent processing means retrying a successful request has no further effect.

## Ticket

SEND:key:message adds a pending delivery if unseen for that key. ACK:key:message completes an existing pending delivery once. Ignore early acknowledgements. Return pending/completed counts across all keys.

## Reproduce

From the project root run `java Run.java 42`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `SEND:a:X SEND:a:X` | `1/0` |
| `SEND:a:X ACK:a:X` | `0/1` |
| `ACK:a:X SEND:a:X` | `1/0` |
| `SEND:a:X ACK:a:X SEND:a:X` | `0/1` |
| `SEND:a:X SEND:b:X ACK:a:X` | `1/1` |
| `ACK:x:A ACK:x:A` | `0/0` |
