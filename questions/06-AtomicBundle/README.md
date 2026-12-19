# 06 · Atomic Bundle

Order operations · Stretch

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

Atomic means all changes succeed together or none take effect. Staging is keeping a private working copy.

## Ticket

Start with five units each of A and B. TAKE and PUT stage changes. END commits only if every intermediate balance stayed nonnegative. Otherwise discard the entire batch. Ignore unfinished batches. Return A/B.

## Reproduce

From the project root run `java Run.java 06`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `TAKE:A:2 END:x:0` | `3/5` |
| `TAKE:B:4` | `5/5` |
| `TAKE:A:6 PUT:A:3 END:x:0` | `5/5` |
| `TAKE:B:5 TAKE:A:7 END:x:0` | `5/5` |
| `TAKE:A:9 END:x:0 PUT:B:1 END:x:0` | `5/6` |
| `PUT:B:2 END:x:0 TAKE:B:3` | `5/7` |
