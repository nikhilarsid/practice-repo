# 24 · Recent Keys

Event processing · Core

## Vocabulary

A positive span precedes key:time events. Times are nonnegative seconds in nondecreasing order. Use at most 10000 events and values below one million. Output sequences use commas.

Least recently used eviction discards the key whose last access was earliest.

## Ticket

Here span is capacity. Each event reads a key, loading it on a miss. Return misses followed by a slash and the final keys from oldest to newest access. Break timestamp ties by arrival order.

## Reproduce

From the project root run `java Run.java 24`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `3 a:0` | `1/a` |
| `1 a:0 a:0` | `1/a` |
| `2 a:1 b:2 a:3 c:4` | `3/a,c` |
| `3 x:1 y:1 x:1` | `2/y,x` |
| `2 a:0 b:1 c:2 a:3` | `4/c,a` |
| `1` | `0/` |
