# 53 · Time Slice

Worker dispatch · Stretch

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

A quantum is the maximum uninterrupted time per turn. Unfinished jobs rejoin the queue.

## Ticket

All jobs arrive at zero. Give each job up to k seconds per turn in FIFO order. Return IDs in completion order. Total cost is at most 100000.

## Reproduce

From the project root run `java Run.java 53`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `2 a:0:1` | `a` |
| `2 a:0:4 b:0:1` | `b,a` |
| `2 a:0:2 b:0:1` | `a,b` |
| `1 a:0:3 b:0:2 c:0:1` | `c,b,a` |
| `3 a:0:6 b:0:4` | `a,b` |
| `1` | “” (empty) |
