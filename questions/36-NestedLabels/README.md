# 36 · Nested Labels

Parsing and normalization · Stretch

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

A nested label encloses another label. The inner label must close first.

## Ticket

Space-separated +name opens a label and -name closes the most recent one. Names are case-sensitive. Return the maximum open depth or INVALID on any mismatch or unfinished label.

## Reproduce

From the project root run `java Run.java 36`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `+a -a` | `1` |
| `+a +b -b -a` | `2` |
| `+a +b -a -b` | `INVALID` |
| `+a` | `INVALID` |
| `-z` | `INVALID` |
| `+a -a +b +c -c -b` | `2` |
