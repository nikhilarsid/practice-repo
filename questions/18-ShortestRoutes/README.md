# 18 · Shortest Routes

Routing and dependencies · Stretch

## Vocabulary

The first two names are start and end. Each remaining A>B token is a directed edge from A to B. Both named nodes exist even without edges. Allow duplicates, cycles and up to 300 nodes.

Two routes are distinct when their sequences of nodes differ.

## Ticket

Count shortest directed routes from start to end modulo 1000000007. Count the empty route once when start equals end.

## Reproduce

From the project root run `java Run.java 18`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a a a>a` | `1` |
| `a b a>b a>b` | `1` |
| `a d a>b a>c b>d c>d` | `2` |
| `a b a>b a>c c>b` | `1` |
| `a c c>a` | `0` |
| `a e a>b a>c b>d c>d d>e d>b` | `2` |
