# 22 · Live Users

Event processing · Core

## Vocabulary

A positive span precedes key:time events. Times are nonnegative seconds in nondecreasing order. Use at most 10000 events and values below one million. Output sequences use commas.

A frequency map counts multiple occurrences of the same key.

## Ticket

After each event emit the number of distinct keys seen in the inclusive time range [time − span, time].

## Reproduce

From the project root run `java Run.java 22`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `3 a:0` | `1` |
| `3 a:0 b:3` | `1,2` |
| `3 a:0 a:2 b:4` | `1,1,2` |
| `1 x:0 y:0 z:2` | `1,2,1` |
| `2 a:1 b:2 a:3 c:4` | `1,2,2,3` |
| `2` | “” (empty) |
