# Queues

## What is a Queue?

A Queue follows **FIFO** — **First In, First Out**.

Like a line at a coffee shop:
- New customers join at the **back**
- Customers are served from the **front**
- Fair — first come, first served!

---

## Visual Diagram

```
      ADD (offer) ->              -> REMOVE (poll)
                  +---+---+---+---+
           BACK ->| D | C | B | A |-> FRONT
                  +---+---+---+---+
                  (last in)   (first out)
```

**Step by step:**
```
Start:            []
offer("Alice"):   [Alice]
offer("Bob"):     [Alice, Bob]
offer("Charlie"): [Alice, Bob, Charlie]
peek():            returns "Alice" (unchanged)
poll():            returns "Alice", queue = [Bob, Charlie]
poll():            returns "Bob",   queue = [Charlie]
```

---

## Core Operations

| Operation | What it does | Time |
|-----------|-------------|------|
| `offer(x)` | Add x to the back | O(1) |
| `poll()` | Remove & return front | O(1) |
| `peek()` | See front without removing | O(1) |
| `isEmpty()` | Check if empty | O(1) |
| `size()` | Number of items | O(1) |

---

## Stack vs Queue

```
STACK (LIFO)              QUEUE (FIFO)

push ->  +---+            offer ->  +---+
         | C | <- pop              | A | -> poll
         | B |                     | B |
         | A |                     | C | <- offer
         +---+                     +---+
 Last in = first out        First in = first out
```

---

## Real-World Uses

- **Printer spooler** — Jobs printed in order submitted
- **Keyboard buffer** — Keystrokes processed in order typed
- **BFS algorithm** — Breadth-first search uses a queue
- **Customer service** — Call center queues
- **CPU task scheduling** — OS schedules processes in order

---

## Key Takeaways

1. Think **FIFO** — like any real-world line/queue
2. Add to **back**, remove from **front**
3. In Java: `Queue<T> q = new LinkedList<>()`
4. Use `offer()`/`poll()` (returns null) over `add()`/`remove()` (throws exception)
