# Stacks

## What is a Stack?

A Stack is a collection that follows **LIFO** — **Last In, First Out**.

Think of a stack of plates at a buffet:
- You always **add** a plate to the **top**
- You always **take** a plate from the **top**
- You can't grab from the middle without moving others

---

## Visual Diagram

```
   PUSH ->  +---------+  -> POP
            |  "Dog"  |  <- TOP (last added, first removed)
            +---------+
            |  "Cat"  |
            +---------+
            | "Bird"  |  <- BOTTOM (first added, last removed)
            +---------+
```

**Operations:**
```
push("Apple")     pop()           peek()
     |              |               |
 +--------+     +--------+      +--------+
 | Apple  | TOP | Banana | TOP  | Banana | TOP (unchanged)
 +--------+     +--------+      +--------+
 | Banana |     | Cherry |      | Cherry |
 +--------+     +--------+      +--------+
 | Cherry |    returns "Banana" returns "Banana"
 +--------+
```

---

## Core Operations

| Operation | What it does | Time |
|-----------|-------------|------|
| `push(x)` | Add x to the top | O(1) |
| `pop()` | Remove & return top | O(1) |
| `peek()` | See top without removing | O(1) |
| `isEmpty()` | Check if stack has items | O(1) |
| `size()` | Number of items | O(1) |

---

## How It Works (Step by Step)

```
Start: []

push(10): [10]
push(20): [10, 20]
push(30): [10, 20, 30]

peek():    returns 30, stack still [10, 20, 30]

pop():     returns 30, stack now  [10, 20]
pop():     returns 20, stack now  [10]

isEmpty(): false
```

---

## Real-World Uses

- **Undo/Redo** — Every action pushed, Ctrl+Z pops
- **Browser back button** — Pages pushed as you navigate
- **Balanced brackets** — Compiler checks `{[()]}` validity
- **Function call stack** — How your program tracks method calls

---

## Key Takeaways

1. Think **LIFO** — like a physical stack of anything
2. All operations are **O(1)** — super fast!
3. In Java, use `java.util.Stack` or `java.util.Deque` (preferred)
4. The call stack in every program IS a stack — recursion uses it
