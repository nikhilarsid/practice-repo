# 23 · Token Bucket

Event processing · Stretch

## Vocabulary

A positive span precedes key:time events. Times are nonnegative seconds in nondecreasing order. Use at most 10000 events and values below one million. Output sequences use commas.

A token is permission for one request. A bucket stores at most two tokens.

## Ticket

Use one global bucket initially full at time zero. Add one token at each positive multiple of span, capped at two. Consume one when possible. Return accepted count.

## Reproduce the failure

Input `5 a:0 a:4 a:5` produced `2`. The contract requires `3`.

## Diagnosis and repair

Track elapsed whole periods. Moving the refill anchor to the request time loses fractional progress. Advance the anchor even when full and discard excess tokens. Otherwise an idle period allows an unlimited burst.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static int refill(int tokens, int periods) {
-        return tokens + periods;
+        return Math.min(2, tokens + periods);
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
             int periods = (e.time() - anchor) / data.span;
             tokens = Policy.refill(tokens, periods);
-            anchor = e.time();
+            anchor += periods * data.span;
             if (tokens > 0) {
                 tokens--;
```

## Verify

Run `java Run.java 23 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
