# 35 · Route Template

Parsing and normalization · Stretch

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

A wildcard matches multiple possible paths. A segment is a nonempty name between slashes.

## Ticket

The request contains a pattern and path separated by a space, without outer slashes. A single star matches exactly one segment. A double star matches zero or more. Other segments are literal. Return YES or NO. Each side has at most 100 segments.

## Reproduce the failure

Input `a/** a` produced `NO`. The contract requires `YES`.

## Diagnosis and repair

Use a table indexed by consumed pattern and path lengths. Double star can be empty or extend itself by one segment. Single star advances both indices once. Compare literals by value, including the entire segment.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean matches(String p, String s) {
-        return p.equals("*") || s.startsWith(p);
+        return p.equals("*") || s.equals(p);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -11,5 +11,5 @@
             int j = 0;
             while (j <= path.length) {
-                if (p.equals("**")) ok[i][j] = j > 0 && ok[i - 1][j - 1];
+                if (p.equals("**")) ok[i][j] = ok[i - 1][j] || j > 0 && ok[i][j - 1];
                 else if (j > 0) ok[i][j] = ok[i - 1][j - 1] && Policy.matches(p, path[j - 1]);
                 j++;
```

## Verify

Run `java Run.java 35 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
