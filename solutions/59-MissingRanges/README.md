# 59 · Missing Ranges

Stream recovery and data quality · Core

## Vocabulary

Input contains one or more key:offset:value rows in arrival order. A key identifies an independent stream. Offsets are integers from 0 to 100000. Values are signed integers of magnitude at most one billion. Join outputs with commas.

A missing range is a maximal consecutive run of absent offsets.

## Ticket

There is one stream. Ignore values. Between zero and the largest received offset, report missing inclusive ranges as start-end in ascending order, even for singletons. Avoid scanning every possible offset.

## Reproduce the failure

Input `a:2:1` produced `0-2`. The contract requires `0-1`.

## Diagnosis and repair

Sort and deduplicate offsets before advancing a cursor. A gap starts at the first unseen number and ends immediately before the received offset. With 0 and 2 the entire missing interval is 1-1.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static String range(int from, int observed) {
-        return from+"-"+observed;
+        return from+"-"+(observed - 1);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -2,5 +2,5 @@
     static String run(String request) {
         Input data = new Input(request);
-        Set<Integer> offsets = new LinkedHashSet<>();
+        Set<Integer> offsets = new TreeSet<>();
         for (Row r : data.rows) offsets.add(r.offset());
         StringJoiner out = new StringJoiner(",");
```

## Verify

Run `java Run.java 59 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
