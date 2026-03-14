# Binary Search

## What is Binary Search?

Binary search finds a target in a **sorted array** by repeatedly **halving** the search space.

**Key requirement: the array MUST be sorted!**

Like finding a word in a dictionary — you don't start from page 1!
You open to the middle, then decide: go left or right?

---

## Visual Diagram

Search for **38** in: `[2, 5, 8, 12, 16, 23, 38, 45, 57, 72, 91]`

```
Step 1: Check MIDDLE
[2, 5, 8, 12, 16, | 23 | 38, 45, 57, 72, 91]
                    ^ mid=23
23 < 38 -> search RIGHT half

Step 2: Check middle of right half
[38, 45, | 57 | 72, 91]
          ^ mid=57
57 > 38 -> search LEFT half

Step 3: Check middle of remaining
[38] <- only element left, mid=38
38 == 38 -> FOUND!

Total steps: 3 (instead of 7 with linear search!)
```

---

## How It Works (Code Logic)

```
left = 0, right = last index

while left <= right:
    mid = (left + right) / 2

    if arr[mid] == target -> FOUND! return mid
    if arr[mid] < target  -> target is RIGHT -> left = mid + 1
    if arr[mid] > target  -> target is LEFT  -> right = mid - 1

return -1 (not found)
```

---

## Why O(log n)?

Each step **halves** the remaining elements:

```
1,000,000 elements
    500,000 after step 1
    250,000 after step 2
    125,000 after step 3
      ...
          1 after step 20

log2(1,000,000) is approx 20 steps!
```

| Array Size | Linear Search | Binary Search |
|-----------|---------------|---------------|
| 10 | 10 steps | 4 steps |
| 100 | 100 steps | 7 steps |
| 1,000 | 1,000 steps | 10 steps |
| 1,000,000 | 1,000,000 steps | 20 steps |

---

## Key Takeaways

1. **Array must be sorted** — always!
2. **O(log n)** — incredibly fast for large datasets
3. Each comparison **eliminates half** the remaining possibilities
4. Works iteratively or recursively
5. Built-in Java: `Arrays.binarySearch(arr, target)`
