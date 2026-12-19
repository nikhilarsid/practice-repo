# 05 · Wait List

Order operations · Core

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

FIFO means first in, first out. A group at the head blocks smaller groups behind it.

## Ticket

JOIN appends a unique ID with a group size of 1–5. EXIT removes it. SEAT offers that many seats to the queue, serving whole groups from the front until one cannot fit. Unused seats disappear. Return served IDs in order separated by commas.

## Reproduce the failure

Input `JOIN:a:5 SEAT:x:5` produced `(empty)`. The contract requires `a`.

## Diagnosis and repair

Insertion order preserves arrival time only when duplicate joins do not remove or replace a group. Inspect the head before removing it. A rejected head stays first for the next offer. Deduct each served size from the same offer.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean valid(int n) {
-        return n >= 1 && n < 5;
+        return n >= 1 && n <= 5;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
         for (Action a : data.actions) {
             int seats = a.units();
-            if (a.verb().equals("JOIN") && Policy.valid(seats)) queue.put(a.id(), seats);
+            if (a.verb().equals("JOIN") && Policy.valid(seats)) queue.putIfAbsent(a.id(), seats);
             if (a.verb().equals("EXIT")) queue.remove(a.id());
             if (a.verb().equals("SEAT")) {
@@ -12,5 +12,5 @@
                 while (it.hasNext()) {
                     var group = it.next();
-                    if (group.getValue() > seats) continue;
+                    if (group.getValue() > seats) break;
                     seats -= group.getValue();
                     result.add(group.getKey());
```

## Verify

Run `java Run.java 05 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
