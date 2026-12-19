# 28 · Shift Selection

Booking and capacity · Core

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

A greedy choice commits to one locally best candidate at each step.

## Ticket

Choose the largest possible number of pairwise nonoverlapping shifts. Return the count.

## Reproduce

From the project root run `java Run.java 28`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `0-2` | `1` |
| `0-2 2-5` | `2` |
| `0-4 3-5 4-8` | `2` |
| `1-7 2-3 4-5` | `2` |
| `1-2 1-2` | `1` |
| `8-9 2-8 0-2` | `3` |
