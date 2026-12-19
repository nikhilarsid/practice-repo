# 59 · Missing Ranges

Stream recovery and data quality · Core

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

A missing range is a maximal consecutive run of absent offsets.

## Ticket

There is one stream. Ignore values. Between zero and the largest received offset, report missing inclusive ranges as start-end in ascending order, even for singletons. Avoid scanning every possible offset.

## Reproduce

From the project root run `java Run.java 59`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a:0:1` | “” (empty) |
| `a:2:1` | `0-1` |
| `x:0:1 x:2:3` | `1-1` |
| `x:2:7 x:1:0 x:0:0` | “” (empty) |
| `a:1:1 a:1:3 a:5:0` | `0-0,2-4` |
| `x:4:1 x:0:1 x:3:2` | `1-2` |
