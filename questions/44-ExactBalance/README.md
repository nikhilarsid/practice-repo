# 44 · Exact Balance

Metrics and reconciliation · Core

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

A prefix sum is the total through a position. Two prefix sums differ by the intervening segment total.

## Ticket

Count nonempty contiguous segments totaling k, including overlapping ones. k is a signed int. Target linear expected time.

## Reproduce

From the project root run `java Run.java 44`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `3 1 2` | `1` |
| `0 0 0 0` | `6` |
| `2 1 1 1` | `2` |
| `4 1 1` | `0` |
| `-1 -1 0 -1` | `4` |
| `0 1000000000 1000000000 1000000000 -1000000000` | `1` |
