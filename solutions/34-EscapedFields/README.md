# 34 · Escaped Fields

Parsing and normalization · Core

## Vocabulary

Input is one nonempty line of at most 2000 ASCII characters. Delimiters are literal. Preserve case unless the ticket says otherwise.

Escaping makes a special character literal for one position.

## Ticket

A comma separates fields. A tilde escapes exactly the next character, including another tilde. Keep a trailing unmatched tilde. Return field lengths separated by commas, including empty fields.

## Reproduce the failure

Input `a,,` produced `1,0`. The contract requires `1,0,0`.

## Diagnosis and repair

A consumed escape resets immediately. Two tildes represent one literal character, so a comma after them is a separator. Always append the last length, adding one for an unfinished escape.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static boolean escape(char c, boolean pending) {
-        return c == '~' ;
+        return c == '~' && !pending;
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -17,5 +17,6 @@
             pending = false;
         }
-        if (size > 0) out.add(""+size);
+        if (pending) size++;
+        out.add(""+size);
         return out.toString();
     }
```

## Verify

Run `java Run.java 34 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
