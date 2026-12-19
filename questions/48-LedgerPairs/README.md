# 48 · Ledger Pairs

Metrics and reconciliation · Core

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

A complement is the amount needed to reach a target.

## Ticket

Count unordered pairs of distinct positions that sum to signed int k. Repeated amounts are separate transactions. Target linear expected time.

## Reproduce

From the project root run `java Run.java 48`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `4 2` | `0` |
| `4 2 2 2 2` | `6` |
| `5 1 1 4 4` | `4` |
| `0 -1 1` | `1` |
| `3 2 2 4` | `0` |
| `0 0 0 -1 1` | `2` |
