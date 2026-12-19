# 02 · Parcel Lifecycle

Order operations · Core

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

A terminal state has no outgoing transitions.

## Ticket

NEW creates a parcel. Only NEW → PACK → SHIP → DONE and NEW or PACK → CANCEL are allowed. Ignore other events. Return the final state of the last referenced ID or NONE.

## Reproduce

From the project root run `java Run.java 02`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `NEW:a:0` | `NEW` |
| `PACK:x:0` | `NONE` |
| `NEW:x:0 PACK:x:0 SHIP:x:0 CANCEL:x:0` | `SHIP` |
| `NEW:x:0 CANCEL:x:0 NEW:x:0` | `CANCEL` |
| `NEW:z:0 PACK:z:0 NEW:y:0 SHIP:z:0 DONE:z:0` | `DONE` |
| `NEW:x:0 PACK:x:0 CANCEL:x:0` | `CANCEL` |
