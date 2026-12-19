# 07 · Local Picks

Discovery and ranking · Core

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

A tie-breaker orders rows whose main scores are equal.

## Ticket

Select rows in the exact group named by key. Return up to limit IDs by descending score, then alphabetical ID. IDs are unique.

## Reproduce the failure

Input `IN 1 a:IND:9 b:IN:2` produced `a`. The contract requires `b`.

## Diagnosis and repair

A partial group match lets IN accept IND. Match whole keys. Reverse only the score comparison so a tie keeps a before b. Limit after filtering to prevent unrelated rows consuming slots.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,9 +1,9 @@
 final class Policy {
     static boolean local(Item r, String key) {
-        return r.group().startsWith(key);
+        return r.group().equals(key);
     }
 
     static Comparator<Item> order() {
-        return Comparator.comparingInt(Item::score).thenComparing(Item::id);
+        return Comparator.comparingInt(Item::score).reversed().thenComparing(Item::id);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -3,8 +3,7 @@
         Input data = new Input(request);
         return data.rows.stream()
-                .limit(data.limit)
                 .filter(r -> Policy.local(r, data.key))
                 .sorted(Policy.order())
-                .distinct()
+                .limit(data.limit)
                 .map(Item::id)
                 .collect(java.util.stream.Collectors.joining(","));
```

## Verify

Run `java Run.java 07 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
