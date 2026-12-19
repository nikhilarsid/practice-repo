# 33 · Release Compare

Parsing and normalization · Core

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

Dotted versions are sequences of numeric components. Missing trailing components count as zero.

## Ticket

Compare two space-separated version strings. Each component is 0–9999 with optional leading zeros. Return LT, EQ or GT.

## Reproduce

From the project root run `java Run.java 33`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `1 1` | `EQ` |
| `1.10 1.2` | `GT` |
| `2 2.0.1` | `LT` |
| `02.1 2.1` | `EQ` |
| `3.1 3` | `GT` |
| `1.0 1` | `EQ` |
