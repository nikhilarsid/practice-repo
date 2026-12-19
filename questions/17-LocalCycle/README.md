# 17 · Local Cycle

Routing and dependencies · Stretch

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

A back edge returns to a node on the current recursion path.

## Ticket

Return YES if a directed cycle is reachable from start, otherwise NO. End is just another node.

## Reproduce

From the project root run `java Run.java 17`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a b` | `NO` |
| `a z a>b b>a` | `YES` |
| `a z z>z` | `NO` |
| `a z a>b a>c b>d c>d` | `NO` |
| `a b a>a` | `YES` |
| `a z a>b a>b` | `NO` |
