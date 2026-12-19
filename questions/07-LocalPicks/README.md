# 07 · Local Picks

Discovery and ranking · Core

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

A tie-breaker orders rows whose main scores are equal.

## Ticket

Select rows in the exact group named by key. Return up to limit IDs by descending score, then alphabetical ID. IDs are unique.

## Reproduce

From the project root run `java Run.java 07`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `IN 1 a:IN:2` | `a` |
| `IN 2 b:IN:4 a:IN:4` | `a,b` |
| `IN 1 a:IND:9 b:IN:2` | `b` |
| `X 0 a:X:1` | “” (empty) |
| `X 2 a:X:1 b:X:8 c:X:4` | `b,c` |
| `Z 3 a:Y:0` | “” (empty) |
