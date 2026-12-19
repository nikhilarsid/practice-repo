# 29 · Conflict Pairs

Booking and capacity · Stretch

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

An unordered pair counts two different row positions once, including identical bookings.

## Ticket

Count all pairs with positive overlap. Avoid scanning every pair. Target O(n log n) time.

## Reproduce

From the project root run `java Run.java 29`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `0-1` | `0` |
| `0-2 2-4` | `0` |
| `1-3 1-3 1-3` | `3` |
| `0-8 1-2 3-4` | `2` |
| `0-4 1-5 2-6 3-7` | `6` |
| `1-4 2-3 3-5` | `2` |
