# 14 · Relay Distance

Routing and dependencies · Core

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

Breadth-first search visits nodes by increasing hop count.

## Ticket

Return the minimum number of directed edges from start to end, or -1 if unreachable.

## Reproduce

From the project root run `java Run.java 14`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a a` | `0` |
| `a b a>b` | `1` |
| `a c c>a` | `-1` |
| `a d a>b a>c c>e e>d b>d` | `2` |
| `a c a>b b>a b>c` | `2` |
| `a z` | `-1` |
