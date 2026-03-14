# Hash Table Exercises

## Exercise 1: First Non-Repeating Character

Find the first character in a string that appears exactly once.

**Algorithm:** Two passes — build frequency map, then find first with count 1.

**Example:** `"aabcbd"` -> `'c'` (a appears twice, b appears twice, c appears once first)

---

## Exercise 2: Group Anagrams

Group words that are anagrams of each other.

**Key insight:** Sort each word's characters. Anagrams will have the same sorted form (e.g., "eat", "tea", "ate" all sort to "aet").

Use the sorted form as the HashMap key.

**Example:**
```
["eat","tea","tan","ate","nat","bat"]
-> [["eat","tea","ate"], ["tan","nat"], ["bat"]]
```

---

## Exercise 3: Count Subarrays with Sum K

Count the number of subarrays whose elements sum to exactly `k`.

**Key insight:** Use **prefix sums** + HashMap. If `prefix[j] - prefix[i] == k`, then subarray `i+1..j` has sum `k`. Initialize with `{0: 1}` for the empty prefix.

**Example:** `[1,1,1]`, k=2 -> 2 subarrays: `[1,1]` at indices 0-1 and 1-2.

---

## How to Run

```
cd /home/adil/DT&A/18_Hash_Tables/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
