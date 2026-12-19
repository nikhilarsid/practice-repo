# 31 · Object Path

Parsing and normalization · Core

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

A canonical path gives one absolute name for equivalent directory locations.

## Ticket

Normalize slash-separated paths from root. Ignore empty components and a single dot. Double dot moves up one level without going above root. Keep other names literally.

## Reproduce the failure

Input `a/b/../c` produced `/b/c`. The contract requires `/a/c`.

## Diagnosis and repair

A stack unwinds the newest component. Removing the first component instead changes the parent of a/b. Only the exact dot is special, so .env remains a valid filename.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean skip(String s) {
-        return s.isEmpty() || s.startsWith(".") && !s.equals("..");
+        return s.isEmpty() || s.equals(".") && !s.equals("..");
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
             if (Policy.skip(s)) continue;
             if (s.equals("..")) {
-                if (!parts.isEmpty()) parts.removeFirst();
+                if (!parts.isEmpty()) parts.removeLast();
             }
             else parts.add(s);
```

## Verify

Run `java Run.java 31 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
