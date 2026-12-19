# 12 · Review Threshold

Discovery and ranking · Stretch

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

A mean is the sum divided by the count. A threshold is an inclusive lower bound.

## Ticket

Key is a numeric minimum mean. Limit is the minimum number of reviews. Aggregate all rows by ID across groups. Return qualifying IDs alphabetically.

## Reproduce

From the project root run `java Run.java 12`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `3 1 a:x:3` | `a` |
| `3 2 a:x:5` | “” (empty) |
| `0 1 a:x:-1 a:y:0` | “” (empty) |
| `4 2 b:x:3 b:y:5 a:x:4 a:y:4` | `a,b` |
| `2 0 a:x:1` | “” (empty) |
| `1 0 b:x:2` | `b` |
