# 11 · Fair Feed

Discovery and ranking · Stretch

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

Round robin means taking one item per active group per pass.

## Ticket

Exclude the group named by key. Visit groups in first appearance order, consuming one ID per group per pass in arrival order. Stop at limit or exhaustion.

## Reproduce

From the project root run `java Run.java 11`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `x 1 a:a:1` | `a` |
| `x 2 a:g:1 b:g:2 c:h:1` | `a,c` |
| `x 1 a:g:1 b:h:2` | `a` |
| `x 3 a:x:2` | “” (empty) |
| `x 9 a:g:1 b:g:2 c:h:1` | `a,c,b` |
| `x 0 a:g:2` | “” (empty) |
