# 36 · Nested Labels

Parsing and normalization · Stretch

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

A nested label encloses another label. The inner label must close first.

## Ticket

Space-separated +name opens a label and -name closes the most recent one. Names are case-sensitive. Return the maximum open depth or INVALID on any mismatch or unfinished label.

## Reproduce the failure

Input `+a +b -b -a` produced `INVALID`. The contract requires `2`.

## Diagnosis and repair

Use the newest opener for each close. For +a +b -b -a the depth falls from two to zero, so retain the peak separately. A nonempty stack at the end signals missing closes.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean closes(Deque<String> open, String name) {
-        return !open.isEmpty() && open.removeFirst().equals(name);
+        return !open.isEmpty() && open.removeLast().equals(name);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -10,5 +10,5 @@
             peak = Math.max(peak, open.size());
         }
-        return ""+peak;
+        return open.isEmpty() ? ""+peak : "INVALID";
     }
 }
```

## Verify

Run `java Run.java 36 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
