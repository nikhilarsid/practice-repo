# 05 · Wait List

Order operations · Core

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

FIFO means first in, first out. A group at the head blocks smaller groups behind it.

## Ticket

JOIN appends a unique ID with a group size of 1–5. EXIT removes it. SEAT offers that many seats to the queue, serving whole groups from the front until one cannot fit. Unused seats disappear. Return served IDs in order separated by commas.

## Reproduce

From the project root run `java Run.java 05`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `JOIN:a:2 SEAT:x:2` | `a` |
| `JOIN:a:5 SEAT:x:5` | `a` |
| `JOIN:z:4 JOIN:a:1 SEAT:x:2` | “” (empty) |
| `JOIN:a:3 JOIN:a:1 SEAT:x:1` | “” (empty) |
| `JOIN:z:2 JOIN:b:1 SEAT:x:3` | `z,b` |
| `JOIN:x:4 EXIT:x:0 JOIN:b:5 SEAT:x:2 SEAT:x:5` | `b` |
