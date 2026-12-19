# 09 · Search Hints

Discovery and ranking · Core

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

A prefix is a sequence at the beginning of a word.

## Ticket

Ignore group. Match IDs by case-insensitive prefix key. Return the first limit distinct lowercase matches in arrival order. Use locale-independent casing.

## Reproduce

From the project root run `java Run.java 09`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a 1 Apple:x:1` | `apple` |
| `A 2 art:x:2` | `art` |
| `ab 2 cab:x:0 ab:x:2` | `ab` |
| `a 2 A:x:1 a:y:2 AX:x:3` | `a,ax` |
| `x 3 zoo:x:1` | “” (empty) |
| `b 0 B:x:3` | “” (empty) |
