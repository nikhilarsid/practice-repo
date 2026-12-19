# 37 · Tenant Notes

Service and storage bugs · Core

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

A tenant is an independent customer account. A composite key uses more than one field to identify a row.

## Ticket

The key is tenant/document with a slash. PUT replaces the body. GET emits the body or MISSING. DEL removes only that document.

## Reproduce

From the project root run `java Run.java 37`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `PUT:a/x:ok GET:a/x:_` | `ok` |
| `PUT:a/x:A GET:b/x:_` | `MISSING` |
| `PUT:a/x:X DEL:a/x:_ GET:a/x:_` | `MISSING` |
| `PUT:a/x:A PUT:b/x:B GET:a/x:_ GET:b/x:_` | `A,B` |
| `GET:a/z:_` | `MISSING` |
| `PUT:a/x:A DEL:b/x:_ GET:a/x:_` | `A` |
