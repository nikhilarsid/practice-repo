# 57 · Late Arrival

Stream recovery and data quality · Core

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

A watermark is a lower bound derived from the latest observed event time.

## Ticket

Treat offset as event time. Reject a row only when it is more than five seconds behind the greatest time already seen for its key. Return the sum of accepted values as a long.

## Reproduce

From the project root run `java Run.java 57`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a:10:1 a:5:3` | `4` |
| `x:10:5 x:6:2 x:4:7` | `7` |
| `a:30:2 b:1:4` | `6` |
| `a:0:1000000000 a:1:1000000000 a:2:1000000000` | `3000000000` |
| `a:6:1 a:0:2` | `1` |
| `x:8:-4 x:8:2` | `-2` |
