# 51 · Queue Limit

Worker dispatch · Core

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

Capacity includes the running job and all waiting jobs.

## Ticket

A single FIFO worker admits at most k unfinished jobs at once. Release completed jobs before testing each arrival. Output rejected IDs only.

## Reproduce

From the project root run `java Run.java 51`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `1 a:0:3 b:1:1` | `b` |
| `1 a:0:3 b:3:2` | “” (empty) |
| `2 a:0:4 b:1:2 c:5:1 d:5:1` | `d` |
| `2 a:0:3 b:0:3 c:0:1` | `c` |
| `1 a:0:2 b:2:1 c:3:1` | “” (empty) |
| `3` | “” (empty) |
