# 56 · Tombstone Merge

Stream recovery and data quality · Core

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

A tombstone is a deletion marker. Compaction retains only the newest version of each key.

## Ticket

Select the highest offset per key. Last arrival wins equal offsets. Value −1 is a deletion. Emit remaining key:value pairs sorted by key.

## Reproduce the failure

Input `x:3:-1 x:2:7` produced `x:7`. The contract requires `(empty)`.

## Diagnosis and repair

Discarding a tombstone before comparison resurrects an older row. Keep deletion markers until every version competes, then filter the winners. Equality favors the incoming row.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static Row newer(Row old, Row next) {
-        return next.offset() > old.offset() ? next : old;
+        return next.offset() >= old.offset() ? next : old;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -4,5 +4,5 @@
         Map<String, Row> latest = new TreeMap<>();
         for (Row r : data.rows) {
-            if (r.value() != -1) latest.merge(r.key(), r, Policy::newer);
+            latest.merge(r.key(), r, Policy::newer);
         }
         StringJoiner out = new StringJoiner(",");
```

## Verify

Run `java Run.java 56 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
