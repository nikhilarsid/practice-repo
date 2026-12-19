# 46 · Batch Capacity

Metrics and reconciliation · Stretch

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

A feasible capacity lets all packages ship in at most k nonempty consecutive loads without reordering.

## Ticket

Readings are positive weights. Return the smallest possible capacity. k is between one and the number of packages.

## Reproduce

From the project root run `java Run.java 46`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `1 2 3` | `5` |
| `2 2 3` | `3` |
| `2 1 2 3 4` | `6` |
| `3 2 2 2` | `2` |
| `2 1000000000 1000000000 1000000000` | `2000000000` |
| `1 1000000000 1000000000 1000000000` | `3000000000` |
