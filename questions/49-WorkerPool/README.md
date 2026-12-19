# 49 · Worker Pool

Worker dispatch · Core

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

A worker processes one job at a time. Its availability is the first time it can begin another.

## Ticket

Start k workers numbered 0 through k−1 at time zero. Assign jobs in input order to the worker with earliest availability, breaking ties by lower worker number, even after idle periods. Return worker:finish pairs.

## Reproduce

From the project root run `java Run.java 49`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `1 a:0:2` | `0:2` |
| `2 a:0:3 b:0:2 c:1:4` | `0:3,1:2,1:6` |
| `1 a:5:2` | `0:7` |
| `2 a:3:1 b:4:2` | `0:4,1:6` |
| `1 a:0:5 b:2:2` | `0:5,0:7` |
| `3` | “” (empty) |
