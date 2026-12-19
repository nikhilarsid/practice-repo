# 38 · Version Guard

Service and storage bugs · Core

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

Optimistic locking accepts a write only if its expected version equals the stored version.

## Ticket

SET:key:version attempts a write and emits OK or STALE. A missing row has version 0. Success increments by one. GET emits current version. Versions are 0–999.

## Reproduce the failure

Input `SET:x:2 GET:x:_` produced `OK,1`. The contract requires `STALE,0`.

## Diagnosis and repair

A future version is just as invalid as an older one. Test equality and increment only after acceptance. Otherwise a rejected retry can invalidate the next correct request.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean accept(int current, int expected) {
-        return expected >= current;
+        return expected == current;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -10,5 +10,5 @@
                 boolean ok = Policy.accept(v, Integer.parseInt(c.value()));
                 result.add(ok ? "OK" : "STALE");
-                versions.save(c.key(), v + 1);
+                if (ok) versions.save(c.key(), v + 1);
             }
         }
```

## Verify

Run `java Run.java 38 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
