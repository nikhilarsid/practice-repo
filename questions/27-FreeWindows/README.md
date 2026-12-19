# 27 · Free Windows

Booking and capacity · Core

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

Clipping means restricting a slot to the portion inside another interval.

## Ticket

The first slot is the working day. Return all maximal free slots inside it after subtracting remaining bookings. Format as comma-separated start-end pairs in time order.

## Reproduce

From the project root run `java Run.java 27`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `1-9` | `1-9` |
| `1-9 3-5` | `1-3,5-9` |
| `1-9 2-8 3-4` | `1-2,8-9` |
| `1-9 12-15` | `1-9` |
| `2-5 0-8` | “” (empty) |
| `0-8 6-7 1-5 2-3` | `0-1,5-6,7-8` |
