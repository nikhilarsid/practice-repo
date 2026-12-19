# 30 · Max Paid Hours

Booking and capacity · Stretch

## Vocabulary

Every start-end token is a half-open time interval [start,end). It includes start and excludes end. Times are integers between 0 and 100000. Each request has 1–500 slots of positive length in arbitrary order.

A prefix optimum is the best result obtainable from the first several sorted rows.

## Ticket

Choose nonoverlapping shifts maximizing total duration. Return paid hours. Adjacent shifts are compatible.

## Reproduce

From the project root run `java Run.java 30`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `0-4` | `4` |
| `0-4 4-8` | `8` |
| `0-6 5-7` | `6` |
| `0-9 1-2 3-5` | `9` |
| `0-3 3-7 6-8` | `7` |
| `0-2 1-5 5-8 8-9` | `8` |
