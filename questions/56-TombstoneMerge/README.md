# 56 · Tombstone Merge

Stream recovery and data quality · Core

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

A tombstone is a deletion marker. Compaction retains only the newest version of each key.

## Ticket

Select the highest offset per key. Last arrival wins equal offsets. Value −1 is a deletion. Emit remaining key:value pairs sorted by key.

## Reproduce

From the project root run `java Run.java 56`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `x:2:3` | `x:3` |
| `x:3:-1 x:2:7` | “” (empty) |
| `b:2:5 a:4:8 b:2:7` | `a:8,b:7` |
| `a:1:5 a:2:-1` | “” (empty) |
| `x:3:8 x:1:-1` | `x:8` |
| `a:1:-1 a:1:4` | `a:4` |
