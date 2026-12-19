# 37 · Tenant Notes

Service and storage bugs · Core

## Vocabulary

Commands are op:key:value separated by spaces. Names are case-sensitive alphanumeric strings. An underscore marks an unused field. Each request starts with an empty in-memory store. Join responses with commas.

A tenant is an independent customer account. A composite key uses more than one field to identify a row.

## Ticket

The key is tenant/document with a slash. PUT replaces the body. GET emits the body or MISSING. DEL removes only that document.

## Reproduce the failure

Input `PUT:a/x:A GET:b/x:_` produced `A`. The contract requires `MISSING`.

## Diagnosis and repair

Document names repeat across customers. Keep both key components for reads and writes. A delete must remove the row because saving a blank body leaves a visible document.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static String id(Command c) {
-        return c.key().split("/")[1];
+        return c.key();
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -9,5 +9,5 @@
                 case "PUT" -> notes.save(id, c.value());
                 case "GET" -> result.add(Objects.requireNonNullElse(notes.read(id), "MISSING"));
-                case "DEL" -> notes.save(id, "");
+                case "DEL" -> notes.delete(id);
             }
         }
```

## Verify

Run `java Run.java 37 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
