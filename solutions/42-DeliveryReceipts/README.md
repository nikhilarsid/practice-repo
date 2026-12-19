# 42 · Delivery Receipts

Service and storage bugs · Stretch

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

Idempotent processing means retrying a successful request has no further effect.

## Ticket

SEND:key:message adds a pending delivery if unseen for that key. ACK:key:message completes an existing pending delivery once. Ignore early acknowledgements. Return pending/completed counts across all keys.

## Reproduce the failure

Input `ACK:a:X SEND:a:X` produced `1/1`. The contract requires `1/0`.

## Diagnosis and repair

A receipt belongs to a key and message together. Retain completion markers to reject late duplicates. Check pending membership before counting a completion so an early ACK cannot suppress a future send.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static String id(Command c) {
-        return c.value();
+        return c.key()+"/"+c.value();
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -7,7 +7,7 @@
             String id = Policy.id(c);
             if (c.op().equals("SEND")) {
-                pending.save(id, true);
+                if (!done.contains(id)) pending.save(id, true);
             }
-            else if (!done.contains(id)) {
+            else if (pending.read(id) != null) {
                 pending.delete(id);
                 done.add(id);
```

## Verify

Run `java Run.java 42 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
