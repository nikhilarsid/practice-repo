# 08 · Best Offer

Discovery and ranking · Core

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

An offer is one seller’s price for a product.

## Ticket

Within key group, retain the cheapest strictly positive price per ID. Return up to limit id:price pairs in alphabetical ID order.

## Reproduce the failure

Input `x 1 b:x:2 a:x:4` produced `b:2`. The contract requires `a:4`.

## Diagnosis and repair

Zero means unavailable and cannot beat a real price. Min merges repeated products even if the expensive offer arrives last. Sort by product before taking the prefix.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean usable(Item x, String key) {
-        return x.group().equals(key) && x.score() >= 0;
+        return x.group().equals(key) && x.score() > 0;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -2,7 +2,7 @@
     static String run(String request) {
         Input data = new Input(request);
-        Map<String, Integer> prices = new LinkedHashMap<>();
+        Map<String, Integer> prices = new TreeMap<>();
         for (Item r : data.rows) {
-            if (Policy.usable(r, data.key)) prices.merge(r.id(), r.score(), Math::max);
+            if (Policy.usable(r, data.key)) prices.merge(r.id(), r.score(), Math::min);
         }
         return String.join(",", prices.entrySet().stream()
```

## Verify

Run `java Run.java 08 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
