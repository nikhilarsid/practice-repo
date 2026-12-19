# 06 · Atomic Bundle

Order operations · Stretch

## Vocabulary

Each space-separated event is verb:id:units. IDs are case-sensitive. Units are small nonnegative integers. A zero can stand for an unused field.

Atomic means all changes succeed together or none take effect. Staging is keeping a private working copy.

## Ticket

Start with five units each of A and B. TAKE and PUT stage changes. END commits only if every intermediate balance stayed nonnegative. Otherwise discard the entire batch. Ignore unfinished batches. Return A/B.

## Reproduce the failure

Input `TAKE:B:4` produced `5/1`. The contract requires `5/5`.

## Diagnosis and repair

Sharing one map leaks failed and unfinished writes. Copy it at every boundary. Remember any deficit until END, even if a later PUT repairs it. Reset the failure flag so the next independent batch can succeed.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -5,5 +5,5 @@
 
     static Map<String, Integer> stage(Map<String, Integer> source) {
-        return source;
+        return new HashMap<>(source);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -9,9 +9,9 @@
                 if (valid) live = draft;
                 draft = Policy.stage(live);
-                valid = valid;
+                valid = true;
             }
             else{
                 int next = draft.merge(a.id(), Policy.signed(a), Integer::sum);
-                valid = next >= 0;
+                valid &= next >= 0;
             }
         }
```

## Verify

Run `java Run.java 06 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
