# 21 · Replay Filter

Event processing · Core

## Vocabulary

A positive span precedes key:time events. Times are nonnegative seconds in nondecreasing order. Use at most 10000 events and values below one million. Output sequences use commas.

Deduplication suppresses repeat deliveries for a fixed period.

## Ticket

Emit accepted key:time events. Accept the first event per key and any event at least span seconds after that key’s last accepted event.

## Reproduce

From the project root run `java Run.java 21`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `5 a:0` | `a:0` |
| `5 a:0 a:4 a:5` | `a:0,a:5` |
| `5 a:0 a:4 a:6` | `a:0,a:6` |
| `1 a:0 b:0 a:0` | `a:0,b:0` |
| `2 x:0 x:2 x:4` | `x:0,x:2,x:4` |
| `3` | “” (empty) |
