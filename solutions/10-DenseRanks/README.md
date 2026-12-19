# 10 · Dense Ranks

Discovery and ranking · Core

## Vocabulary

Requests start with key and nonnegative limit, followed by zero or more id:group:score rows. Scores are small integers. Output lists use commas. Alphabetical order means Java String order.

Dense ranking assigns equal scores the same rank without skipping the next number.

## Ticket

Within key group return IDs in the highest limit distinct score bands. Order by decreasing score, preserving input order inside each band. IDs are unique.

## Reproduce the failure

Input `x 1 b:x:2 a:x:2` produced `b`. The contract requires `b,a`.

## Diagnosis and repair

A band includes every tie. Count distinct keys in a reverse ordered map, then flatten each list. A limit of one can still produce two IDs.

## Changes in context

```diff
--- starter/Policy.java
+++ fixed/Policy.java
@@ -1,5 +1,5 @@
 final class Policy {
     static Map<Integer, List<String>> bands() {
-        return new TreeMap<>(Comparator.naturalOrder());
+        return new TreeMap<>(Comparator.reverseOrder());
     }
 }
--- starter/Service.java
+++ fixed/Service.java
@@ -6,5 +6,5 @@
             if (r.group().equals(data.key)) bands.computeIfAbsent(r.score(), k -> new ArrayList<>()).add(r.id());
         }
-        return String.join(",", bands.values().stream().flatMap(List::stream).limit(data.limit).toList());
+        return String.join(",", bands.values().stream().limit(data.limit).flatMap(List::stream).toList());
     }
 }
```

## Verify

Run `java Run.java 10 solution`. Compare with your implementation using the same six requests. The package prefix only isolates the answer from the exercise.
