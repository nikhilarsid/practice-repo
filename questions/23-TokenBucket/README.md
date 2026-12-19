# 23 · Token Bucket

Event processing · Stretch

## Vocabulary

A positive span precedes key:time events. Times are nonnegative seconds in nondecreasing order. Use at most 10000 events and values below one million. Output sequences use commas.

A token is permission for one request. A bucket stores at most two tokens.

## Ticket

Use one global bucket initially full at time zero. Add one token at each positive multiple of span, capped at two. Consume one when possible. Return accepted count.

## Reproduce

From the project root run `java Run.java 23`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `5 a:0 b:0 c:0` | `2` |
| `5 a:0 a:4 a:5` | `3` |
| `2 a:8 b:8 c:8` | `2` |
| `3 a:1 b:2 c:3 d:5 e:6` | `4` |
| `1 a:0 a:1 a:1 a:1` | `3` |
| `4` | `0` |
