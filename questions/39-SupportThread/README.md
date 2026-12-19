# 39 · Support Thread

Service and storage bugs · Core

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

A thread is a conversation stored under one case ID.

## Ticket

OPEN creates a case with one initial message only if absent. SAY appends to existing cases only. READ emits messages joined by slashes or MISSING. Preserve duplicates and order.

## Reproduce

From the project root run `java Run.java 39`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `OPEN:x:A READ:x:_` | `A` |
| `OPEN:x:A SAY:x:B READ:x:_` | `A/B` |
| `OPEN:x:A OPEN:x:B READ:x:_` | `A` |
| `SAY:x:A READ:x:_` | `MISSING` |
| `OPEN:x:A SAY:x:A READ:x:_` | `A/A` |
| `OPEN:x:A OPEN:y:B SAY:x:C READ:y:_ READ:x:_` | `B,A/C` |
