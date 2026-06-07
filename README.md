# HashMap Implementation in Java

This assignment establishes an efficient Key-Value data tracking ledger using Java's foundational **`HashMap`** architecture from the `java.util` package.

## ⚡ Data Architecture Mechanics

* **Key Uniqueness & Associative Mapping:** A `HashMap` stores associations between unique keys (Student Names) and arbitrary values (Grades). Every key can exist exactly once; supplying duplicate key targets seamlessly replaces the older value.
* **Constant Time Complexity ($O(1)$):** Unlike an `ArrayList` which requires iterating through elements via linear searches, a `HashMap` applies an internal hashing function to the key string, resolving memory bucket indexing immediately to achieve average $O(1)$ speeds for lookups, additions, and updates.
* **How `put()` Handles Modifications:** The underlying system hashes the key to find its bucket. If the key already exists within that bucket array, it overwrites the value; if it's missing, it appends a new data node.
