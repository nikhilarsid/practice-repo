# 08 · Best Offer

Discovery and ranking · Core

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

An offer is one seller’s price for a product.

## Ticket

Within key group, retain the cheapest strictly positive price per ID. Return up to limit id:price pairs in alphabetical ID order.

## Reproduce

From the project root run `java Run.java 08`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `x 2 a:x:4` | `a:4` |
| `x 1 b:x:2 a:x:4` | `a:4` |
| `x 2 a:x:0 a:x:9` | `a:9` |
| `x 2 a:x:2 a:x:7` | `a:2` |
| `x 1 a:y:2 b:x:-1` | “” (empty) |
| `x 0 a:x:5` | “” (empty) |
