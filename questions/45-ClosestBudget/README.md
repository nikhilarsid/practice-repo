# 45 · Closest Budget

Metrics and reconciliation · Core

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

A pair is two different positions. A tie uses the specified secondary rule.

## Ticket

Return the sum closest to signed int k among all pairs of readings. Prefer the smaller sum on equal distance. At least two readings. Target O(n log n).

## Reproduce

From the project root run `java Run.java 45`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `5 2 3` | `5` |
| `4 2 8` | `10` |
| `5 1 3 5` | `4` |
| `0 -3 1 4` | `1` |
| `-2000000000 100000000 900000000 1000000000` | `1000000000` |
| `6 1 2 3` | `5` |
