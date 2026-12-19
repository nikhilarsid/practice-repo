# 31 · Object Path

Parsing and normalization · Core

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

A canonical path gives one absolute name for equivalent directory locations.

## Ticket

Normalize slash-separated paths from root. Ignore empty components and a single dot. Double dot moves up one level without going above root. Keep other names literally.

## Reproduce

From the project root run `java Run.java 31`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a/b` | `/a/b` |
| `a/b/../c` | `/a/c` |
| `/../../x` | `/x` |
| `/.env/./a` | `/.env/a` |
| `x//y/..` | `/x` |
| `.../z` | `/.../z` |
