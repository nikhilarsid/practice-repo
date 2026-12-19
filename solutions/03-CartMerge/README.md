# 03 · Cart Merge

Order operations · Core

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

SKU means stock keeping unit, the identifier for one product variant.

## Ticket

ADD increases quantity. SET replaces it. DEL removes it. Keep at most nine per SKU and remove zero lines. Return number of distinct lines and total units as lines/units.

## Reproduce the failure

Input `ADD:a:7 ADD:a:5` produced `1/5`. The contract requires `1/9`.

## Diagnosis and repair

Adding twice must use the current balance. SET discards that balance. Clamp after summing, then remove zero lines so the size and total agree. For 7 plus 5 the final quantity is 9.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -2,6 +2,6 @@
     static int quantity(Action a, int old) {
         return switch (a.verb()) {
-            case "ADD" -> a.units();
-            case "SET" -> old + a.units();
+            case "ADD" -> old + a.units();
+            case "SET" -> a.units();
             default -> 0;
         };
--- starter/Service.java
+++ fixed/Service.java
@@ -5,5 +5,5 @@
         for (Action a : data.actions) {
             int next = Math.min(9, Policy.quantity(a, cart.getOrDefault(a.id(), 0)));
-            if (next < 0) cart.remove(a.id());
+            if (next == 0) cart.remove(a.id());
             else cart.put(a.id(), next);
         }
```

## Verify

Run `java Run.java 03 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
