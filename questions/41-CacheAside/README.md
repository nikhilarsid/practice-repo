# 41 · Cache Aside

Service and storage bugs · Core

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

A cache holds a copy to speed reads. A negative entry remembers that a row was absent.

## Ticket

PUT writes or replaces a value. DEL deletes it. GET emits the latest value or MISS. Cache every GET including misses. Finish with slash and number of GETs that consulted storage. MISS is reserved.

## Reproduce

From the project root run `java Run.java 41`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `GET:x:_` | `MISS/1` |
| `GET:x:_ GET:x:_` | `MISS,MISS/1` |
| `PUT:x:A GET:x:_ PUT:x:B GET:x:_` | `A,B/2` |
| `PUT:x:A GET:x:_ DEL:x:_ GET:x:_` | `A,MISS/2` |
| `GET:x:_ PUT:x:A GET:x:_` | `MISS,A/2` |
| `PUT:a:X GET:a:_ PUT:b:Y GET:a:_` | `X,X/1` |
