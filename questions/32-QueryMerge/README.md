# 32 · Query Merge

Parsing and normalization · Core

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

A query string contains key-value pairs. Here a colon separates the key from its value.

## Ticket

Split on ampersands. Ignore fields lacking a colon or having an empty key. Lowercase keys, preserve everything after the first colon and keep the last value. Output key:value pairs sorted by key and joined by ampersands.

## Reproduce

From the project root run `java Run.java 32`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `x:1` | `x:1` |
| `A:1&a:2` | `a:2` |
| `T:12:45` | `t:12:45` |
| `b:&a:2` | `a:2&b:` |
| `:x&oops` | “” (empty) |
| `B:v:z&b:&A:2` | `a:2&b:` |
