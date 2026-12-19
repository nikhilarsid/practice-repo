# 35 · Route Template

Parsing and normalization · Stretch

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

A wildcard matches multiple possible paths. A segment is a nonempty name between slashes.

## Ticket

The request contains a pattern and path separated by a space, without outer slashes. A single star matches exactly one segment. A double star matches zero or more. Other segments are literal. Return YES or NO. Each side has at most 100 segments.

## Reproduce

From the project root run `java Run.java 35`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a/* a/b` | `YES` |
| `a/** a` | `YES` |
| `**/b x/y/b` | `YES` |
| `a ab` | `NO` |
| `a/* a/b/c` | `NO` |
| `**/a/** a` | `YES` |
