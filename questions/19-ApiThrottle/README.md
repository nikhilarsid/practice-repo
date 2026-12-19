# 19 · Api Throttle

Event processing · Core

## Vocabulary

A positive span precedes key:time events. Times are nonnegative seconds in nondecreasing order. Use at most 10000 events and values below one million. Output sequences use commas.

A sliding window moves with each request. Its left endpoint is excluded.

## Ticket

Allow at most two accepted events per key in (time − span, time]. Emit Y or N per request without separators.

## Reproduce

From the project root run `java Run.java 19`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `5 a:0 a:1 a:2` | `YYN` |
| `5 a:0 a:1 a:5` | `YYY` |
| `5 a:0 a:0 b:0` | `YYY` |
| `5 a:0 a:1 a:2 a:5` | `YYNY` |
| `1 a:0 a:0 a:0 a:1 a:1` | `YYNYY` |
| `3` | “” (empty) |
