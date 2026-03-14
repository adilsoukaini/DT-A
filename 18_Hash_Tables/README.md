# Hash Tables

## What Is a Hash Table?

Imagine a massive library. If books are shelved randomly, finding "Harry Potter"
means checking every shelf — O(n). But if each book's title is hashed to a shelf
number, you can walk directly to the right shelf — O(1).

A **Hash Table** stores **key-value pairs** and uses a **hash function** to
convert any key into an array index, allowing near-instant lookup, insert, and
delete.

```
Without Hash Table (linear search through array):
  Find "Alice's score": check index 0, 1, 2, 3... O(n)

With Hash Table (direct jump):
  hash("Alice") = 42
  Jump to slot 42: Alice's score is there. O(1)!
```

---

## How the Hash Function Works

The hash function acts as a "converter" — it takes any key and produces a number
(the index in the internal array).

```
             HASH FUNCTION DIAGRAM

  Input Key              Hash Function              Index
  ---------             +--------------+           -------
  "Alice"  -----------> |              | --------> slot 3
  "Bob"    -----------> |  key.hashCode| --------> slot 7
  "Carol"  -----------> |   % capacity | --------> slot 1
  "Diana"  -----------> |              | --------> slot 5
  42       -----------> +--------------+ --------> slot 2

  Formula: index = Math.abs(key.hashCode()) % arrayLength

  Example: "Alice".hashCode() = 63476823
           63476823 % 10 = 3
           -> "Alice" goes in slot 3

  Internal array (capacity = 10):
  +-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+
  | slot0 | slot1 | slot2 | slot3 | slot4 | slot5 | slot6 | slot7 | slot8 | slot9 |
  +-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+
  |       |Carol  |  42   |Alice  |       |Diana  |       |Bob    |       |       |
  |       |score  | data  |score  |       |score  |       |score  |       |       |
  +-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+
```

---

## get() Trace: Looking Up a Value

**get("Alice"):**

```
STEP 1: Run hash function on the key
        hash("Alice") = 3

STEP 2: Go directly to slot 3 in the array
        array[3] = { key: "Alice", value: 95 }

STEP 3: Confirm key matches (in case of collision chain)
        "Alice" == "Alice"? YES.

STEP 4: Return value 95.

Total: 2 steps regardless of how many entries are in the table!
       O(1) lookup!
```

---

## What Is a Collision?

A **collision** happens when two different keys hash to the SAME index.

```
"abc".hashCode() % 10 = 5
"bca".hashCode() % 10 = 5   <-- COLLISION! Both want slot 5.
```

This is unavoidable (infinitely many keys, finite array size). We need a
strategy to handle it.

---

## Collision Solution 1: Chaining (Linked List at Each Slot)

Each slot holds a linked list of all key-value pairs that hash to that slot.

```
Before collision:
  slot 5: -> [ "abc" : 10 ] -> null

After adding "bca" which also hashes to slot 5:
  slot 5: -> [ "abc" : 10 ] -> [ "bca" : 20 ] -> null

And if "cab" also hashes to 5:
  slot 5: -> [ "abc" : 10 ] -> [ "bca" : 20 ] -> [ "cab" : 30 ] -> null

Full table with chaining:

  slot 0: -> null
  slot 1: -> [ "Carol" : 88 ] -> null
  slot 2: -> [ "Eve" : 74 ] -> null
  slot 3: -> [ "Alice" : 95 ] -> null
  slot 4: -> null
  slot 5: -> [ "abc" : 10 ] -> [ "bca" : 20 ] -> [ "cab" : 30 ] -> null
  slot 6: -> null
  slot 7: -> [ "Bob" : 87 ] -> null
  slot 8: -> null
  slot 9: -> null

To find "bca":
  1. hash("bca") = 5
  2. Go to slot 5
  3. Walk the chain: is "abc" == "bca"? No. Is "bca" == "bca"? YES!
  4. Return 20.
  This is still O(1) average (chain is usually very short).
```

---

## Collision Solution 2: Open Addressing (Probe for Next Slot)

Instead of chaining, find the next EMPTY slot when a collision occurs.

```
Adding "abc" -> hashes to slot 5. Slot 5 is empty. Store there.
Adding "bca" -> hashes to slot 5. Slot 5 is TAKEN.
  Probe slot 6: empty! Store "bca" at slot 6.
Adding "xyz" -> hashes to slot 5. Slot 5 taken.
  Probe slot 6: taken. Probe slot 7: empty! Store "xyz" at slot 7.

  slot 5: [ "abc" : 10 ]
  slot 6: [ "bca" : 20 ]   <- stored here due to collision
  slot 7: [ "xyz" : 30 ]   <- stored here due to two collisions
```

---

## Load Factor and Resizing

**Load factor** = (number of entries) / (array capacity)

```
If load factor gets too high, too many collisions occur.
Java's HashMap resizes when load factor > 0.75 (75% full).

Example: capacity = 16, entries = 12
  Load factor = 12/16 = 0.75 -> trigger resize!

Resize process:
  1. Create new array with double capacity (32)
  2. Re-hash ALL existing entries into new array
  3. Old array is discarded

  This is O(n) for the resize, but it happens rarely.
  Amortized: still O(1) per put() operation.

Too LOW load factor: wasted memory.
Too HIGH load factor: too many collisions, degrades to O(n).
Java's 0.75 is a good balance.
```

---

## Core Operations

| Operation | Average Case | Worst Case | Notes |
|-----------|-------------|------------|-------|
| `put(key, value)` | O(1) | O(n) | Worst case: all keys collide into one chain |
| `get(key)` | O(1) | O(n) | Must traverse collision chain in worst case |
| `remove(key)` | O(1) | O(n) | Find and unlink from collision chain |
| `containsKey(key)` | O(1) | O(n) | Same as get |
| `containsValue(v)` | O(n) | O(n) | Must scan all entries |

---

## Hash Table vs Array vs Sorted Array

```
+--------------------+---------+-------------+---------------+
| Operation          | Array   | Sorted Array | Hash Table   |
+--------------------+---------+-------------+---------------+
| Access by index    | O(1)    | O(1)         | N/A           |
| Search for value   | O(n)    | O(log n)     | O(1) avg      |
| Insert             | O(1)*   | O(n)         | O(1) avg      |
| Delete             | O(n)    | O(n)         | O(1) avg      |
| Min/Max            | O(n)    | O(1)         | O(n)          |
+--------------------+---------+-------------+---------------+
* amortized for dynamic arrays

Hash Tables win for search, insert, delete when order doesn't matter.
Sorted arrays/trees win when you need min/max or ordered iteration.
```

---

## Common Use Cases in Code

```java
// 1. Frequency counter — count how many times each word appears
Map<String, Integer> freq = new HashMap<>();
for (String word : words) {
    freq.put(word, freq.getOrDefault(word, 0) + 1);
}

// 2. Two Sum — find two indices that add to target
Map<Integer, Integer> seen = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    int complement = target - nums[i];
    if (seen.containsKey(complement)) {
        return new int[]{seen.get(complement), i};
    }
    seen.put(nums[i], i);
}

// 3. Cache (memoization) — store expensive results
Map<Integer, Long> cache = new HashMap<>();
long fib(int n) {
    if (cache.containsKey(n)) return cache.get(n);
    long result = fib(n-1) + fib(n-2);
    cache.put(n, result);
    return result;
}

// 4. Deduplication — find unique elements
Set<Integer> unique = new HashSet<>(Arrays.asList(arr));
```

---

## HashMap Variants in Java

```
+-------------------+------------------------------------------+
| Class             | Key Property                             |
+-------------------+------------------------------------------+
| HashMap           | Default. Unordered. Fastest.             |
| LinkedHashMap     | Maintains INSERTION ORDER.               |
| TreeMap           | Keys sorted in NATURAL ORDER. O(log n).  |
| HashSet           | Just keys, no values. Unique set.        |
| LinkedHashSet     | Unique set + insertion order.            |
| TreeSet           | Unique set + sorted order.               |
+-------------------+------------------------------------------+
```

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. Hash function maps key -> index. O(1) lookup!        |
|                                                          |
|  2. Collisions are unavoidable but manageable            |
|     Chaining: linked list at each slot                   |
|     Open addressing: probe for next empty slot           |
|                                                          |
|  3. O(1) average for put, get, remove                    |
|     O(n) worst case (very rare with good hash function)  |
|                                                          |
|  4. Load factor controls performance vs memory           |
|     Java resizes at 75% capacity                         |
|                                                          |
|  5. Keys must be hashable and comparable for equality    |
|     Strings, Integers work. Custom objects need          |
|     hashCode() and equals() implemented                  |
|                                                          |
|  6. Use for: frequency counting, caching, deduplication, |
|     fast lookups, Two Sum, grouping items                |
+----------------------------------------------------------+
```
