# 60 · Rebuild Balances

Stream recovery and data quality · Stretch

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

Replay means applying retained events in offset order. A running balance is the total after each event.

## Ticket

Use only the first arrival for each key and offset. Replay each key independently in increasing offset order, skipping gaps. Start at zero. Ignore debits that would make the balance negative. Return sorted key:balance pairs including zero balances.

## Reproduce

From the project root run `java Run.java 60`. Trace a failing request through Input, Service and Policy. Repair the implementation without changing the public contract or the six checks. Keep working cases green and add one regression test of your own.

| Request | Expected response |
| --- | --- |
| `a:0:5` | `a:5` |
| `a:1:-2 a:0:5` | `a:3` |
| `a:0:3 a:0:8` | `a:3` |
| `a:0:3 a:1:-5` | `a:3` |
| `b:1:-4 a:1:2 b:2:5` | `a:2,b:5` |
| `x:0:1000000000 x:1:1000000000 x:2:1000000000` | `x:3000000000` |
