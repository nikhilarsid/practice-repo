# 13 · Archive Walk

Routing and dependencies · Core

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

A descendant is reachable by following one or more outgoing edges.

## Ticket

List all distinct descendants of start except start and end. End is a blocked folder. Never walk through it. If start is blocked return empty. Sort alphabetically with commas.

## Reproduce

From the project root run `java Run.java 13`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a z` | “” (empty) |
| `a z a>b b>c` | `b,c` |
| `a b a>b b>c` | “” (empty) |
| `a x a>z z>a a>b` | `b,z` |
| `a a a>b` | “” (empty) |
| `z z` | “” (empty) |
