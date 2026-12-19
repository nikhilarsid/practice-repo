# 54 · Batch Flush

Worker dispatch · Core

## Vocabulary

A positive parameter k precedes id:arrival:cost jobs in nondecreasing arrival order. IDs are unique. Times are nonnegative integers, costs are positive durations and all totals fit in int. Join output lists with commas.

A flush seals the current batch. A sealed batch cannot receive later jobs.

## Ticket

Group consecutive jobs up to total cost k. A job larger than k ships alone. Return each batch as IDs joined by plus signs, with commas between batches.

## Reproduce

From the project root run `java Run.java 54`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `5 a:0:2 b:1:3` | `a+b` |
| `4 a:0:3 b:0:2 c:1:1` | `a,b+c` |
| `2 a:0:5 b:0:1` | `a,b` |
| `5 a:0:1` | `a` |
| `3 a:0:2 b:1:1 c:1:2 d:2:1` | `a+b,c+d` |
| `2` | “” (empty) |
