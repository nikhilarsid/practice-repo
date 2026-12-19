# 09 · Search Hints

Discovery and ranking · Core

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

A prefix is a sequence at the beginning of a word.

## Ticket

Ignore group. Match IDs by case-insensitive prefix key. Return the first limit distinct lowercase matches in arrival order. Use locale-independent casing.

## Reproduce the failure

Input `A 2 art:x:2` produced `(empty)`. The contract requires `art`.

## Diagnosis and repair

Containing a token in the middle is insufficient. Normalize both sides before comparing. Distinct must see normalized IDs before the limit so Apple and APPLE occupy one slot.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -5,5 +5,5 @@
 
     static boolean match(String id, String key) {
-        return fold(id).contains(key);
+        return fold(id).startsWith(fold(key));
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -5,7 +5,7 @@
                 .map(Item::id)
                 .filter(x -> Policy.match(x, data.key))
+                .map(Policy::fold)
+                .distinct()
                 .limit(data.limit)
-                .distinct()
-                .map(Policy::fold)
                 .toList());
     }
```

## Verify

Run `java Run.java 09 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
