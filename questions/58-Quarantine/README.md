# 58 · Quarantine

Stream recovery and data quality · Stretch

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

A conflicting duplicate has the same key and offset but a different value. Quarantine excludes the entire identity from processing.

## Ticket

Collapse identical deliveries. Permanently disqualify any key and offset with conflicting values. Return the sum of remaining unique values and number of quarantined identities as sum/count.

## Reproduce

From the project root run `java Run.java 58`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `x:0:3 x:0:3` | `3/0` |
| `a:1:3 b:1:4` | `7/0` |
| `x:0:1 x:0:2 x:0:1` | `0/1` |
| `x:0:1 x:0:2 x:0:3` | `0/1` |
| `a:0:5 a:1:5` | `10/0` |
| `a:1:7 b:1:7 a:1:8` | `7/1` |
