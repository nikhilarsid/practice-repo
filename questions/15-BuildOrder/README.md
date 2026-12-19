# 15 · Build Order

Routing and dependencies · Stretch

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

Indegree counts incoming dependencies. A cycle prevents a full build.

## Ticket

Each A>B requires A before B. Return all nodes in a comma-separated build order. Always choose the alphabetically smallest ready node. Return CYCLE if no complete ordering exists.

## Reproduce

From the project root run `java Run.java 15`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a z` | `a,z` |
| `a z a>b` | `a,b,z` |
| `b a b>a` | `b,a` |
| `a b a>b b>a` | `CYCLE` |
| `a c a>c a>c` | `a,c` |
| `x x x>x` | `CYCLE` |
