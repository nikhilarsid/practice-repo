# 33 · Release Compare

Parsing and normalization · Core

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

Dotted versions are sequences of numeric components. Missing trailing components count as zero.

## Ticket

Compare two space-separated version strings. Each component is 0–9999 with optional leading zeros. Return LT, EQ or GT.

## Reproduce the failure

Input `1.10 1.2` produced `LT`. The contract requires `GT`.

## Diagnosis and repair

Lexical ordering places 10 before 2. Compare numeric components and keep going through the longer version. For 2 and 2.0.1 the missing third component is zero.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static int compare(String a, String b) {
-        return a.compareTo(b);
+        return Integer.compare(Integer.parseInt(a), Integer.parseInt(b));
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
         var right = new Input(versions[1]).fields(".");
         int i = 0;
-        while (i < Math.min(left.size(), right.size())) {
+        while (i < Math.max(left.size(), right.size())) {
             int cmp = Policy.compare(i < left.size() ? left.get(i) : "0", i < right.size() ? right.get(i) : "0");
             if (cmp != 0) return cmp < 0 ? "LT" : "GT";
```

## Verify

Run `java Run.java 33 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
