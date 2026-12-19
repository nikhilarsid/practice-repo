# 38 · Version Guard

Service and storage bugs · Core

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

Optimistic locking accepts a write only if its expected version equals the stored version.

## Ticket

SET:key:version attempts a write and emits OK or STALE. A missing row has version 0. Success increments by one. GET emits current version. Versions are 0–999.

## Reproduce

From the project root run `java Run.java 38`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `GET:a:_` | `0` |
| `SET:a:0 SET:a:1 GET:a:_` | `OK,OK,2` |
| `SET:x:2 GET:x:_` | `STALE,0` |
| `SET:x:0 SET:x:0 GET:x:_` | `OK,STALE,1` |
| `SET:a:0 SET:b:1` | `OK,STALE` |
| `SET:a:0 SET:a:0 SET:a:1` | `OK,STALE,OK` |
