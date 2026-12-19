# 24 · Recent Keys

Event processing · Core

## Vocabulary

A positive span precedes key:time events. Times are nonnegative seconds in nondecreasing order. Use at most 10000 events and values below one million. Output sequences use commas.

Least recently used eviction discards the key whose last access was earliest.

## Ticket

Here span is capacity. Each event reads a key, loading it on a miss. Return misses followed by a slash and the final keys from oldest to newest access. Break timestamp ties by arrival order.

## Reproduce the failure

Input `1 a:0 a:0` produced `2/`. The contract requires `1/a`.

## Diagnosis and repair

Access order refreshes a hit, insertion order does not. Evict only after capacity is exceeded. For A B A C with two slots, B must leave because A just became recent.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static LinkedHashMap<String, Boolean> cache() {
-        return new LinkedHashMap<>(16, 0.75f, false);
+        return new LinkedHashMap<>(16, 0.75f, true);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
         for (Event e : data.events) {
             if (cache.put(e.key(), true) == null) misses++;
-            if (cache.size() >= data.span) cache.remove(cache.keySet().iterator().next());
+            if (cache.size() > data.span) cache.remove(cache.keySet().iterator().next());
         }
         return misses+"/"+String.join(",", cache.keySet());
```

## Verify

Run `java Run.java 24 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
