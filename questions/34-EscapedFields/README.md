# 34 · Escaped Fields

Parsing and normalization · Core

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

Escaping makes a special character literal for one position.

## Ticket

A comma separates fields. A tilde escapes exactly the next character, including another tilde. Keep a trailing unmatched tilde. Return field lengths separated by commas, including empty fields.

## Reproduce

From the project root run `java Run.java 34`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `ab,c` | `2,1` |
| `a~,b,c` | `3,1` |
| `a,,` | `1,0,0` |
| `~~,x` | `1,1` |
| `a~` | `2` |
| `,` | `0,0` |
