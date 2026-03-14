# Stack Exercises

## Exercise 1: Reverse a String

**Task:** Implement `reverseString(String str)` using a Stack.

**How:** Push each character onto the stack. Then pop them all — since stacks are LIFO, they come out reversed.

**Example:**
```
Input:  "hello"
Output: "olleh"

Input:  "Java"
Output: "avaJ"
```

---

## Exercise 2: Balanced Brackets

**Task:** Implement `isBalanced(String s)` that returns true if all brackets are properly matched.

**Rules:**
- Every opening bracket `(`, `{`, `[` must have a matching closer
- Brackets must be properly nested — `([)]` is NOT valid

**Examples:**
```
"([{}])"  -> true
"([)]"    -> false  (wrong order)
"(("      -> false  (unclosed)
""        -> true   (empty is valid)
```

---

## Exercise 3: Postfix Expression Evaluator

**Task:** Implement `evalPostfix(String expression)` that evaluates a postfix (Reverse Polish Notation) expression.

**How postfix works:**
- Numbers get pushed onto the stack
- When you see an operator (`+`, `-`, `*`, `/`), pop two numbers, apply the operator, push the result

**Examples:**
```
"3 4 +"              = 3 + 4       = 7
"2 3 * 4 +"          = (2*3) + 4   = 10
"5 1 2 + 4 * + 3 -"  = 5 + (1+2)*4 - 3 = 14
```

**Tip:** When you pop for a binary operator, pop `b` first, then `a`. The operation is `a op b`.

---

## How to Run

```
cd /home/adil/DT&A/02_Stacks/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```

When done, check your answers:
```
javac ExerciseSolution.java && java ExerciseSolution
```
