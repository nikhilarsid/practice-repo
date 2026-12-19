# Java repository debugging practice

60 independent repair tickets · 6 visible checks each · 10 topic groups

Start with [Support Thread](questions/39-SupportThread) for a backend workflow or [Local Picks](questions/07-LocalPicks) for a ranking bug. Each folder contains a small working codebase with deliberate defects. Your goal is to make the smallest correct repair and explain why it works.

## Run a ticket

Install a full JDK 17 or newer. The runner was tested with JDK 21. No build tool, network connection or test library is needed after cloning.

```sh
git clone https://github.com/nikhilarsid/practice-repo.git
cd practice-repo
java Run.java 39
```

An initial failure and a nonzero exit code are expected. Read the ticket README first, then follow a request from `Input.java` through `Service.java` and `Policy.java`. The six checks in `Tests.java` print the request, expected response and actual response on failure. Preserve those checks. Add another `check(...)` call inside main for an edge case you think is missing.

```sh
java Run.java 39
java Run.java 39 solution
java Run.java all solution
```

The last two commands run the reference code separately. They leave your files untouched. To see your progress across the whole collection, run `java Run.java all`. Each ticket runs in a fresh JVM with a ten-second timeout. The runner compiles the selected folders together, so isolate a ticket by number if a different exercise has a compile error.

## Try a timed round

Use one fresh ticket per round. Budget 30 minutes for Core and 40 for Stretch. These are suggested practice targets. Spend the first five minutes reproducing a failure and identifying the rule that was violated. Reserve the last five for a regression test and a short explanation. Try this sequence before browsing the answer folders.

| Round | Ticket | What to practice |
| --- | --- | --- |
| 1 | [39 · Support Thread](questions/39-SupportThread) | Trace a write through a store and read it back |
| 2 | [07 · Local Picks](questions/07-LocalPicks) | Identify which stage loses the correct record |
| 3 | [13 · Archive Walk](questions/13-ArchiveWalk) | Follow a recursive folder structure with exclusions |
| 4 | [19 · API Throttle](questions/19-ApiThrottle) | Trace repeated calls at an exact time boundary |
| 5 | [40 · Snapshot Restore](questions/40-SnapshotRestore) | Reason about shared mutable state |
| 6 | [55 · Commit Frontier](questions/55-CommitFrontier) | Recover progress after out-of-order acknowledgements |

At 5/6, write down the smallest request that still fails. Change only one dimension, such as ID, order, equality or repetition. Explain which stored value differs from the expected state before editing again. Afterward open the matching solution for definitions, a reproduced failure, the reasoning, a focused diff and complete working Java files.

## How the exercises were calibrated

Public candidate accounts describe [a six-check support workflow](https://leetcode.com/discuss/post/8523471/), [hierarchy traversal with filtering and ranking](https://leetcode.com/discuss/post/8595797/) and [a coding problem paired with repository debugging](https://leetcode.com/discuss/post/8633808/amazon-interview-experience-sde2-l5-indi-n5yf/). These are anecdotal reports. Amazon has no affiliation with this collection. All tasks here are original Java simulations. Exact difficulty, tools, time limits and test counts vary. The projects use in-memory services and visible checks so they run offline. The Stretch tickets extend the practice to harder cases.

## Ticket index


### Order operations

| Exercise | Level | Review |
| --- | --- | --- |
| [01 · Stock Hold](questions/01-StockHold) | Core | [Solution](solutions/01-StockHold) |
| [02 · Parcel Lifecycle](questions/02-ParcelLifecycle) | Core | [Solution](solutions/02-ParcelLifecycle) |
| [03 · Cart Merge](questions/03-CartMerge) | Core | [Solution](solutions/03-CartMerge) |
| [04 · Refund Ledger](questions/04-RefundLedger) | Core | [Solution](solutions/04-RefundLedger) |
| [05 · Wait List](questions/05-WaitList) | Core | [Solution](solutions/05-WaitList) |
| [06 · Atomic Bundle](questions/06-AtomicBundle) | Stretch | [Solution](solutions/06-AtomicBundle) |

### Discovery and ranking

| Exercise | Level | Review |
| --- | --- | --- |
| [07 · Local Picks](questions/07-LocalPicks) | Core | [Solution](solutions/07-LocalPicks) |
| [08 · Best Offer](questions/08-BestOffer) | Core | [Solution](solutions/08-BestOffer) |
| [09 · Search Hints](questions/09-SearchHints) | Core | [Solution](solutions/09-SearchHints) |
| [10 · Dense Ranks](questions/10-DenseRanks) | Core | [Solution](solutions/10-DenseRanks) |
| [11 · Fair Feed](questions/11-FairFeed) | Stretch | [Solution](solutions/11-FairFeed) |
| [12 · Review Threshold](questions/12-ReviewThreshold) | Stretch | [Solution](solutions/12-ReviewThreshold) |

### Routing and dependencies

| Exercise | Level | Review |
| --- | --- | --- |
| [13 · Archive Walk](questions/13-ArchiveWalk) | Core | [Solution](solutions/13-ArchiveWalk) |
| [14 · Relay Distance](questions/14-RelayDistance) | Core | [Solution](solutions/14-RelayDistance) |
| [15 · Build Order](questions/15-BuildOrder) | Stretch | [Solution](solutions/15-BuildOrder) |
| [16 · Island Count](questions/16-IslandCount) | Core | [Solution](solutions/16-IslandCount) |
| [17 · Local Cycle](questions/17-LocalCycle) | Stretch | [Solution](solutions/17-LocalCycle) |
| [18 · Shortest Routes](questions/18-ShortestRoutes) | Stretch | [Solution](solutions/18-ShortestRoutes) |

### Event processing

| Exercise | Level | Review |
| --- | --- | --- |
| [19 · Api Throttle](questions/19-ApiThrottle) | Core | [Solution](solutions/19-ApiThrottle) |
| [20 · Session Count](questions/20-SessionCount) | Core | [Solution](solutions/20-SessionCount) |
| [21 · Replay Filter](questions/21-ReplayFilter) | Core | [Solution](solutions/21-ReplayFilter) |
| [22 · Live Users](questions/22-LiveUsers) | Core | [Solution](solutions/22-LiveUsers) |
| [23 · Token Bucket](questions/23-TokenBucket) | Stretch | [Solution](solutions/23-TokenBucket) |
| [24 · Recent Keys](questions/24-RecentKeys) | Core | [Solution](solutions/24-RecentKeys) |

### Booking and capacity

| Exercise | Level | Review |
| --- | --- | --- |
| [25 · Occupied Time](questions/25-OccupiedTime) | Core | [Solution](solutions/25-OccupiedTime) |
| [26 · Meeting Rooms](questions/26-MeetingRooms) | Core | [Solution](solutions/26-MeetingRooms) |
| [27 · Free Windows](questions/27-FreeWindows) | Core | [Solution](solutions/27-FreeWindows) |
| [28 · Shift Selection](questions/28-ShiftSelection) | Core | [Solution](solutions/28-ShiftSelection) |
| [29 · Conflict Pairs](questions/29-ConflictPairs) | Stretch | [Solution](solutions/29-ConflictPairs) |
| [30 · Max Paid Hours](questions/30-MaxPaidHours) | Stretch | [Solution](solutions/30-MaxPaidHours) |

### Parsing and normalization

| Exercise | Level | Review |
| --- | --- | --- |
| [31 · Object Path](questions/31-ObjectPath) | Core | [Solution](solutions/31-ObjectPath) |
| [32 · Query Merge](questions/32-QueryMerge) | Core | [Solution](solutions/32-QueryMerge) |
| [33 · Release Compare](questions/33-ReleaseCompare) | Core | [Solution](solutions/33-ReleaseCompare) |
| [34 · Escaped Fields](questions/34-EscapedFields) | Core | [Solution](solutions/34-EscapedFields) |
| [35 · Route Template](questions/35-RouteTemplate) | Stretch | [Solution](solutions/35-RouteTemplate) |
| [36 · Nested Labels](questions/36-NestedLabels) | Stretch | [Solution](solutions/36-NestedLabels) |

### Service and storage bugs

| Exercise | Level | Review |
| --- | --- | --- |
| [37 · Tenant Notes](questions/37-TenantNotes) | Core | [Solution](solutions/37-TenantNotes) |
| [38 · Version Guard](questions/38-VersionGuard) | Core | [Solution](solutions/38-VersionGuard) |
| [39 · Support Thread](questions/39-SupportThread) | Core | [Solution](solutions/39-SupportThread) |
| [40 · Snapshot Restore](questions/40-SnapshotRestore) | Stretch | [Solution](solutions/40-SnapshotRestore) |
| [41 · Cache Aside](questions/41-CacheAside) | Core | [Solution](solutions/41-CacheAside) |
| [42 · Delivery Receipts](questions/42-DeliveryReceipts) | Stretch | [Solution](solutions/42-DeliveryReceipts) |

### Metrics and reconciliation

| Exercise | Level | Review |
| --- | --- | --- |
| [43 · Rolling Peak](questions/43-RollingPeak) | Core | [Solution](solutions/43-RollingPeak) |
| [44 · Exact Balance](questions/44-ExactBalance) | Core | [Solution](solutions/44-ExactBalance) |
| [45 · Closest Budget](questions/45-ClosestBudget) | Core | [Solution](solutions/45-ClosestBudget) |
| [46 · Batch Capacity](questions/46-BatchCapacity) | Stretch | [Solution](solutions/46-BatchCapacity) |
| [47 · Nearest Rank](questions/47-NearestRank) | Core | [Solution](solutions/47-NearestRank) |
| [48 · Ledger Pairs](questions/48-LedgerPairs) | Core | [Solution](solutions/48-LedgerPairs) |

### Worker dispatch

| Exercise | Level | Review |
| --- | --- | --- |
| [49 · Worker Pool](questions/49-WorkerPool) | Core | [Solution](solutions/49-WorkerPool) |
| [50 · Shortest Job](questions/50-ShortestJob) | Stretch | [Solution](solutions/50-ShortestJob) |
| [51 · Queue Limit](questions/51-QueueLimit) | Core | [Solution](solutions/51-QueueLimit) |
| [52 · Dispatch Deadline](questions/52-DispatchDeadline) | Core | [Solution](solutions/52-DispatchDeadline) |
| [53 · Time Slice](questions/53-TimeSlice) | Stretch | [Solution](solutions/53-TimeSlice) |
| [54 · Batch Flush](questions/54-BatchFlush) | Core | [Solution](solutions/54-BatchFlush) |

### Stream recovery and data quality

| Exercise | Level | Review |
| --- | --- | --- |
| [55 · Commit Frontier](questions/55-CommitFrontier) | Stretch | [Solution](solutions/55-CommitFrontier) |
| [56 · Tombstone Merge](questions/56-TombstoneMerge) | Core | [Solution](solutions/56-TombstoneMerge) |
| [57 · Late Arrival](questions/57-LateArrival) | Core | [Solution](solutions/57-LateArrival) |
| [58 · Quarantine](questions/58-Quarantine) | Stretch | [Solution](solutions/58-Quarantine) |
| [59 · Missing Ranges](questions/59-MissingRanges) | Core | [Solution](solutions/59-MissingRanges) |
| [60 · Rebuild Balances](questions/60-RebuildBalances) | Stretch | [Solution](solutions/60-RebuildBalances) |
