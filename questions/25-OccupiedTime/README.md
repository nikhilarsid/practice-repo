# 25 · Occupied Time

Booking and capacity · Core

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

Union means all time covered by at least one slot.

## Ticket

Return total occupied time. Count overlapping time once.

## Reproduce

From the project root run `java Run.java 25`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `1-4` | `3` |
| `2-3 1-8` | `7` |
| `1-8 2-3 4-9` | `8` |
| `4-6 0-2` | `4` |
| `1-3 3-4` | `3` |
| `0-9 3-5 6-8` | `9` |
