# 39 · Support Thread

Service and storage bugs · Core

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

A thread is a conversation stored under one case ID.

## Ticket

OPEN creates a case with one initial message only if absent. SAY appends to existing cases only. READ emits messages joined by slashes or MISSING. Preserve duplicates and order.

## Reproduce the failure

Input `OPEN:x:A SAY:x:B READ:x:_` produced `B/A`. The contract requires `A/B`.

## Diagnosis and repair

Reopening must preserve the entire list. A reply to an unknown case cannot create it. Append new messages at the tail so the initial message remains first. Leave the existing list in storage and append in arrival order.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean canPost(List<String> history) {
-        return true;
+        return history != null;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,8 +6,8 @@
         for (Command c : data.commands) {
             var history = threads.read(c.key());
-            if (c.op().equals("OPEN") ) threads.save(c.key(), new ArrayList<>(List.of(c.value())));
+            if (c.op().equals("OPEN") && history == null) threads.save(c.key(), new ArrayList<>(List.of(c.value())));
             if (c.op().equals("SAY") && Policy.canPost(history)) {
                 if (history == null) history = new ArrayList<>();
-                history.add(0, c.value());
+                history.add(c.value());
                 threads.save(c.key(), history);
             }
```

## Verify

Run `java Run.java 39 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
