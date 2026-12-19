# 47 · Nearest Rank

Metrics and reconciliation · Core

## Vocabulary

The first integer k is a parameter. The remaining integers are ordered readings. Assume 1–10000 readings, each between −1000000000 and 1000000000. Use long for sums.

The nearest-rank percentile uses the first ordered reading whose cumulative share reaches the requested percentage.

## Ticket

k is an integer percentage from 1 to 100. Sort readings ascending and return the reading at one-based rank ceil(k × count / 100). Count duplicates.

## Reproduce

From the project root run `java Run.java 47`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `50 9 2 5` | `5` |
| `50 1 1 1 9 12` | `1` |
| `100 3 4 8` | `8` |
| `1 9 -2` | `-2` |
| `90 1 2 3 4` | `4` |
| `75 1 1 1 9` | `1` |
