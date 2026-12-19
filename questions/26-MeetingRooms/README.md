# 26 · Meeting Rooms

Booking and capacity · Core

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

Peak concurrency is the largest number of simultaneous bookings.

## Ticket

Return the minimum number of rooms needed to host all bookings. A room can be reused immediately at checkout.

## Reproduce

From the project root run `java Run.java 26`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `1-3` | `1` |
| `1-2 2-4` | `1` |
| `0-9 1-4 2-5` | `3` |
| `1-3 1-3 4-5 0-6` | `3` |
| `1-4 1-4` | `2` |
| `0-2 1-3 2-4` | `2` |
