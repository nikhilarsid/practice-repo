# 52 · Dispatch Deadline

Worker dispatch · Core

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

Waiting time excludes the time spent processing a job.

## Ticket

Run one FIFO worker. Drop a job if it would wait more than k seconds before starting. Rejected jobs consume no time. Output accepted IDs.

## Reproduce

From the project root run `java Run.java 52`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `2 a:0:4 b:2:1` | `a,b` |
| `1 a:0:4 b:0:9 c:4:1` | `a,c` |
| `2 a:5:3` | `a` |
| `1 a:0:3 b:1:2` | `a` |
| `3 a:1:3 b:1:1 c:2:2` | `a,b,c` |
| `2` | “” (empty) |
