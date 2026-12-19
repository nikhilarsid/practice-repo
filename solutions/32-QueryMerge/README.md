# 32 · Query Merge

Parsing and normalization · Core

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

A query string contains key-value pairs. Here a colon separates the key from its value.

## Ticket

Split on ampersands. Ignore fields lacking a colon or having an empty key. Lowercase keys, preserve everything after the first colon and keep the last value. Output key:value pairs sorted by key and joined by ampersands.

## Reproduce the failure

Input `A:1&a:2` produced `a:1`. The contract requires `a:2`.

## Diagnosis and repair

A second colon belongs to the value. Split at the first colon only, retaining empty values. Updating the normalized key replaces stale values even when the case changes.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static int boundary(String pair) {
-        return pair.lastIndexOf(":");
+        return pair.indexOf(":");
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
             int p = Policy.boundary(pair);
             if (p <= 0) continue;
-            sorted.putIfAbsent(pair.substring(0, p).toLowerCase(Locale.ROOT), pair.substring(p + 1));
+            sorted.put(pair.substring(0, p).toLowerCase(Locale.ROOT), pair.substring(p + 1));
         }
         StringJoiner out = new StringJoiner("&");
```

## Verify

Run `java Run.java 32 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
