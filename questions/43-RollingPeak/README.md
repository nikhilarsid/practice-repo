# 43 · Rolling Peak

Metrics and reconciliation · Core

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

A monotonic deque stores candidate indices in decreasing order of their readings.

## Ticket

For each consecutive window of k readings output its maximum, separated by commas. Use linear time. k is between one and the stream length.

## Reproduce

From the project root run `java Run.java 43`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `1 2 1` | `2,1` |
| `3 1 3 2` | `3` |
| `2 5 1 2` | `5,2` |
| `2 -2 -3 -4` | `-2,-3` |
| `2 3 3 4` | `3,4` |
| `3 1 5 3 2 0` | `5,5,3` |
