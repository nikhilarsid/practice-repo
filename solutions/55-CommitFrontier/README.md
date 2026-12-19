# 55 · Commit Frontier

Stream recovery and data quality · Stretch

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

A committed offset is the next position a consumer must read. A gap is a missing acknowledgement.

## Ticket

Every row acknowledges its offset. Ignore value. After each row emit that key’s smallest unacknowledged offset starting from zero. Duplicates and out-of-order arrivals are possible.

## Reproduce the failure

Input `a:2:0 a:1:0 a:0:0` produced `0,0,1`. The contract requires `0,0,3`.

## Diagnosis and repair

An acknowledgement ahead of a gap must wait. Record it in a per-key set. When the gap closes, consume all consecutive pending offsets. Seeing 2,1,0 moves the frontier from zero directly to three.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -5,5 +5,5 @@
         int accept(int offset) {
             if (offset >= next) pending.add(offset);
-            if (pending.remove(next)) next++;
+            while (pending.remove(next)) next++;
             return next;
         }
--- starter/Service.java
+++ fixed/Service.java
@@ -5,5 +5,5 @@
         StringJoiner out = new StringJoiner(",");
         for (Row row : data.rows) {
-            var c = cursors.computeIfAbsent("global", k -> new Policy.Cursor());
+            var c = cursors.computeIfAbsent(row.key(), k -> new Policy.Cursor());
             out.add(""+c.accept(row.offset()));
         }
```

## Verify

Run `java Run.java 55 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
