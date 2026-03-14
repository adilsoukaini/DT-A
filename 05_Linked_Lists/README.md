# Linked Lists

## What is a Linked List?

A Linked List is a chain of **nodes** where each node holds:
1. A **value** (the data)
2. A **pointer** (reference to the next node)

Unlike arrays, nodes are scattered in memory — they're connected by pointers, not by physical location.

---

## Visual Diagram

```
Array (contiguous memory):
+----+----+----+----+
| 10 | 20 | 30 | 40 |
+----+----+----+----+
 [0]  [1]  [2]  [3]

Linked List (scattered memory, connected by pointers):
         +--------+    +--------+    +--------+    +--------+
HEAD ->  | 10 | --+--> | 20 | --+--> | 30 | --+--> | 40 |  X|
         +--------+    +--------+    +--------+    +--------+
          data  next    data  next    data  next    data  null
```

---

## Operations

### Append (add to end) -- O(n)
```
Before: [10] -> [20] -> [30] -> null
append(40)
After:  [10] -> [20] -> [30] -> [40] -> null
```

### Prepend (add to front) -- O(1)
```
Before: [10] -> [20] -> [30] -> null
prepend(5)
After:  [5] -> [10] -> [20] -> [30] -> null
         ^ new head
```

### Delete -- O(n)
```
Before: [10] -> [20] -> [30] -> null
delete(20): find 20, bypass it
After:  [10] ---------> [30] -> null
                ^
        20's next becomes 10's next
```

### Reverse -- O(n)
```
Before: [10] -> [20] -> [30] -> null
After:  null <- [10] <- [20] <- [30]  ->  HEAD = [30]

Step by step, flipping each pointer direction.
```

---

## Time Complexity

| Operation | Time | Why |
|-----------|------|-----|
| Access by index | O(n) | Must walk from head |
| Search | O(n) | Must check each node |
| Prepend | O(1) | Just update head |
| Append | O(n) | Must walk to end |
| Insert (middle) | O(n) | Must find position |
| Delete | O(n) | Must find node first |

---

## Array vs Linked List

```
                    Array       Linked List
Access by index:    O(1) YES    O(n) NO
Insert at front:    O(n) NO     O(1) YES
Insert at middle:   O(n) NO     O(n) NO (but no shifting)
Memory:             Contiguous  Scattered
Size:               Fixed*      Dynamic
```

---

## Key Takeaways

1. A linked list is a **chain** — follow the links to travel
2. Great for **frequent insertions/deletions** at the front
3. Poor for **random access** — no jumping to index 5 instantly
4. The last node always points to **null** (end of chain)
5. Always track the **head** — lose it and you lose the whole list!
