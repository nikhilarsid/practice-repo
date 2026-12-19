# 16 · Island Count

Routing and dependencies · Core

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

A weak component is a maximal group connected when edge direction is ignored.

## Ticket

Count weak components including isolated nodes.

## Reproduce

From the project root run `java Run.java 16`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a b` | `2` |
| `a a` | `1` |
| `a b b>a` | `1` |
| `a b a>b b>a` | `1` |
| `a b c>d d>e` | `3` |
| `a c b>a b>c c>c` | `1` |
