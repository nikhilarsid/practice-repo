# 58 · Quarantine

Stream recovery and data quality · Stretch

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

A conflicting duplicate has the same key and offset but a different value. Quarantine excludes the entire identity from processing.

## Ticket

Collapse identical deliveries. Permanently disqualify any key and offset with conflicting values. Return the sum of remaining unique values and number of quarantined identities as sum/count.

## Reproduce the failure

Input `a:1:3 b:1:4` produced `0/1`. The contract requires `7/0`.

## Diagnosis and repair

The identity is the pair, so offsets can repeat across streams. Compare numeric values, remember every conflict in a set and never restore a quarantined row. Repeating the original value cannot erase a conflict.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -4,5 +4,5 @@
 
     static Id identify(Row r) {
-        return new Id("", r.offset());
+        return new Id(r.key(), r.offset());
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -8,5 +8,4 @@
             Integer old = first.putIfAbsent(id, r.value());
             if (old != null && old != r.value()) bad.add(id);
-            else bad.remove(id);
         }
         bad.forEach(first::remove);
```

## Verify

Run `java Run.java 58 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
