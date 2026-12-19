# 40 · Snapshot Restore

Service and storage bugs · Stretch

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

A snapshot is a point-in-time copy. Aliasing occurs when two references share one mutable list.

## Ticket

ADD:key:item appends. SAVE:key:name stores a snapshot for that key. LOAD:key:name replaces its list from a snapshot if present. GET emits slash-separated items or EMPTY. Snapshots remain reusable.

## Reproduce

From the project root run `java Run.java 40`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `GET:a:_` | `EMPTY` |
| `ADD:a:X SAVE:a:s ADD:a:Y LOAD:a:s GET:a:_` | `X` |
| `SAVE:a:s ADD:a:Y LOAD:a:s GET:a:_` | `EMPTY` |
| `ADD:a:X SAVE:a:s LOAD:b:s GET:b:_` | `EMPTY` |
| `ADD:a:X LOAD:a:z GET:a:_` | `X` |
| `ADD:a:X SAVE:a:s LOAD:a:s ADD:a:Y LOAD:a:s GET:a:_` | `X` |
