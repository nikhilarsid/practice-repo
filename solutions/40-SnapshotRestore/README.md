# 40 · Snapshot Restore

Service and storage bugs · Stretch

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

A snapshot is a point-in-time copy. Aliasing occurs when two references share one mutable list.

## Ticket

ADD:key:item appends. SAVE:key:name stores a snapshot for that key. LOAD:key:name replaces its list from a snapshot if present. GET emits slash-separated items or EMPTY. Snapshots remain reusable.

## Reproduce the failure

Input `ADD:a:X SAVE:a:s ADD:a:Y LOAD:a:s GET:a:_` produced `X/Y`. The contract requires `X`.

## Diagnosis and repair

Both boundaries require isolation. Copy at SAVE to exclude later writes. Copy again at LOAD to avoid mutating the saved version through the restored list. Include the owning key so identical snapshot names can coexist.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static List<String> copy(List<String> rows) {
-        return rows;
+        return new ArrayList<>(rows);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -5,5 +5,5 @@
         StringJoiner out = new StringJoiner(",");
         for (Command c : data.commands) {
-            String id = c.value();
+            String id = c.key()+"/"+c.value();
             List<String> rows = live.read(c.key());
             if (rows == null) rows = new ArrayList<>();
@@ -12,5 +12,5 @@
                 case "SAVE" -> saved.save(id, Policy.copy(rows));
                 case "LOAD" -> {
-                    if (saved.read(id) != null) rows = saved.read(id);
+                    if (saved.read(id) != null) rows = Policy.copy(saved.read(id));
                 }
                 case "GET" -> out.add(rows.isEmpty() ? "EMPTY" : String.join("/", rows));
```

## Verify

Run `java Run.java 40 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
