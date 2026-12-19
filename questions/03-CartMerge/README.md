# 03 · Cart Merge

Order operations · Core

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

SKU means stock keeping unit, the identifier for one product variant.

## Ticket

ADD increases quantity. SET replaces it. DEL removes it. Keep at most nine per SKU and remove zero lines. Return number of distinct lines and total units as lines/units.

## Reproduce

From the project root run `java Run.java 03`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `ADD:a:2` | `1/2` |
| `ADD:a:7 ADD:a:5` | `1/9` |
| `ADD:a:3 SET:a:2` | `1/2` |
| `SET:x:0` | `0/0` |
| `ADD:x:3 ADD:y:2 DEL:x:0` | `1/2` |
| `SET:x:9 ADD:y:8 ADD:x:2` | `2/17` |
