# 10 · Dense Ranks

Discovery and ranking · Core

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

Dense ranking assigns equal scores the same rank without skipping the next number.

## Ticket

Within key group return IDs in the highest limit distinct score bands. Order by decreasing score, preserving input order inside each band. IDs are unique.

## Reproduce

From the project root run `java Run.java 10`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `x 1 a:x:2` | `a` |
| `x 1 b:x:2 a:x:2` | `b,a` |
| `x 2 a:x:1 b:x:4 c:x:3` | `b,c` |
| `x 0 a:x:1` | “” (empty) |
| `x 1 a:y:5 b:x:-2 c:x:-1` | `c` |
| `x 2 a:x:5 b:x:5 c:x:2 d:x:1` | `a,b,c` |
