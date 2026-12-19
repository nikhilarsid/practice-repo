# 01 · Stock Hold

Order operations · Core

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

A hold temporarily removes stock from the available pool.

## Ticket

Start with five shared units. H reserves a positive quantity once per active ID. R releases its whole hold. Ignore invalid operations. Return free units followed by active hold count, separated by a slash.

## Reproduce

From the project root run `java Run.java 01`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `H:a:2` | `3/1` |
| `H:a:5` | `0/1` |
| `H:a:2 R:a:0` | `5/0` |
| `H:a:3 H:b:3` | `2/1` |
| `H:a:2 H:a:1 R:a:0 R:a:0` | `5/0` |
| `H:a:0 H:b:5 R:b:0 H:b:4` | `1/1` |
