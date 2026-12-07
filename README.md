### SafePay: Real-Time UPI Fraud Monitoring System

#### Problem Statement

As Unified Payments Interface (UPI) payments grow rapidly, scammers use tricks like repeating the same payment (duplicate replays), sending many small payments quickly, splitting money to stay under limits, and routing funds through mule accounts. Checking every transaction as it happens is tough because slow, basic checks cause delays when traffic is heavy. We need a fast, lightweight system that can spot these suspicious patterns in real time without using too much time or memory.

#### Abstract

SafePay is a Java program that checks simulated UPI payment streams for suspicious activity using core Data Structures and Algorithms (DSA). Using a simple built-in number generator (a Linear Congruential Generator) to create sample transactions—with account IDs, timestamps, amounts, and merchant details—the program runs six checks to catch risky behavior:

* Duplicate Replay Detection: Uses hash maps and counters to spot repeated transaction IDs and count unique payments in linear time, O(n).
* Structured Transfer Auditing: Uses pruned backtracking to find groups of smaller transfers that add up to a target amount.
* Exact-Amount Sequence Tracking: Combines prefix sums with a hash map to find back-to-back transactions that add up to a specific total in O(n) time.
* High-Velocity Burst Detection: Uses a sliding window to find the shortest streak of consecutive payments that crosses a set amount (such as ₹50,000) in O(n) time.
* Temporal Window Querying: Uses binary search on sorted timestamps to count how many transactions happen between two times, t1 and t2, in O(log n) time.
* Rolling Peak Monitoring: Uses a monotonic deque (a double-ended queue kept in order) to track the highest payment amount in a moving window per account in amortized O(n) time.

By comparing slow brute-force checks against these faster algorithms on larger batches of data, SafePay shows how choosing the right data structures makes real-time fraud detection fast and practical.
