# 55 · Commit Frontier

Stream recovery and data quality · Stretch

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

A committed offset is the next position a consumer must read. A gap is a missing acknowledgement.

## Ticket

Every row acknowledges its offset. Ignore value. After each row emit that key’s smallest unacknowledged offset starting from zero. Duplicates and out-of-order arrivals are possible.

## Reproduce

From the project root run `java Run.java 55`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a:0:1` | `1` |
| `a:2:0 a:1:0 a:0:0` | `0,0,3` |
| `a:0:0 b:1:0` | `1,0` |
| `a:0:0 a:0:1` | `1,1` |
| `a:1:0 b:0:0 a:0:0` | `0,1,2` |
| `a:3:0 a:0:0 a:2:0 a:1:0` | `0,1,1,4` |
