# 02 · Parcel Lifecycle

Order operations · Core

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

A terminal state has no outgoing transitions.

## Ticket

NEW creates a parcel. Only NEW → PACK → SHIP → DONE and NEW or PACK → CANCEL are allowed. Ignore other events. Return the final state of the last referenced ID or NONE.

## Reproduce the failure

Input `NEW:x:0 PACK:x:0 SHIP:x:0 CANCEL:x:0` produced `CANCEL`. The contract requires `SHIP`.

## Diagnosis and repair

Allowing cancellation after shipment rewrites history. Whitelist the two cancellable states. A second creation must preserve an existing parcel, otherwise DONE can be reopened. Walk NEW, PACK, SHIP, CANCEL to see why SHIP survives.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -2,9 +2,9 @@
     static boolean allowed(String old, String next) {
         return switch (next) {
-            case "NEW" -> true;
+            case "NEW" -> old.equals("NONE");
             case "PACK" -> old.equals("NEW");
             case "SHIP" -> old.equals("PACK");
             case "DONE" -> old.equals("SHIP");
-            case "CANCEL" -> !old.equals("DONE");
+            case "CANCEL" -> old.equals("NEW") || old.equals("PACK");
             default -> false;
         };
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
         for (Action a : data.actions) {
             key = a.id();
-            String old = states.getOrDefault("last", "NONE");
+            String old = states.getOrDefault(key, "NONE");
             if (Policy.allowed(old, a.verb())) states.put(key, a.verb());
         }
```

## Verify

Run `java Run.java 02 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
