# 50 · Shortest Job

Worker dispatch · Stretch

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

Nonpreemptive scheduling means a running job finishes before another starts.

## Ticket

One worker runs at most k jobs. Whenever free, pick the shortest available job, breaking ties by alphabetical ID. If none are available jump to the next arrival. Emit IDs in execution order.

## Reproduce

From the project root run `java Run.java 50`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `1 x:0:2` | `x` |
| `2 b:0:4 a:0:1` | `a,b` |
| `3 x:0:2 z:1:5 a:2:1` | `x,a,z` |
| `2 b:1:2 a:1:2` | `a,b` |
| `3 a:4:5 b:5:1 c:6:1` | `a,b,c` |
| `2` | “” (empty) |
