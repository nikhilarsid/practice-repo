# 01 · Stock Hold

Order operations · Core

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

A hold temporarily removes stock from the available pool.

## Ticket

Start with five shared units. H reserves a positive quantity once per active ID. R releases its whole hold. Ignore invalid operations. Return free units followed by active hold count, separated by a slash.

## Reproduce the failure

Input `H:a:5` produced `5/0`. The contract requires `0/1`.

## Diagnosis and repair

A request for all five units is valid. Strict comparison strands the last unit. Release must remove the stored hold and restore its original size, even when R carries zero. Removing first also makes repeated releases harmless.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean fits(int n, int free) {
-        return n > 0 && n < free;
+        return n > 0 && n <= free;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -11,5 +11,5 @@
             else if (a.verb().equals("R")) {
                 Integer held = holds.remove(a.id());
-                if (held != null) free += a.units();
+                if (held != null) free += held;
             }
         }
```

## Verify

Run `java Run.java 01 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
