# 41 · Cache Aside

Service and storage bugs · Core

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

A cache holds a copy to speed reads. A negative entry remembers that a row was absent.

## Ticket

PUT writes or replaces a value. DEL deletes it. GET emits the latest value or MISS. Cache every GET including misses. Finish with slash and number of GETs that consulted storage. MISS is reserved.

## Reproduce the failure

Input `GET:x:_ GET:x:_` produced `MISS,MISS/2`. The contract requires `MISS,MISS/1`.

## Diagnosis and repair

Invalidate both positive and negative entries on every mutation to that key. The cached MISS is a real cached answer. Treating it as absent causes repeated storage reads.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean cold(String value) {
-        return value == null || value.equals("MISS");
+        return value == null ;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -19,5 +19,5 @@
                 if (c.op().equals("PUT")) database.save(k, c.value());
                 else database.delete(k);
-                if (c.op().equals("DEL")) cache.delete(k);
+                cache.delete(k);
             }
         }
```

## Verify

Run `java Run.java 41 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
