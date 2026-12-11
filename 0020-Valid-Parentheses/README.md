# [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/)

**Difficulty**: 🟢 Easy  
**Tags**: String, Stack, Bracket Sequences

---

## Problem Description

Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine if the input string is valid.

An input string is valid if:

	- Open brackets must be closed by the same type of brackets.

	- Open brackets must be closed in the correct order.

	- Every close bracket has a corresponding open bracket of the same type.

 

Example 1:

**Input:** s = "()"

**Output:** true

Example 2:

**Input:** s = "()[]{}"

**Output:** true

Example 3:

**Input:** s = "(]"

**Output:** false

Example 4:

**Input:** s = "([])"

**Output:** true

Example 5:

**Input:** s = "([)]"

**Output:** false

 

**Constraints:**

	- `1 <= s.length <= 104`

	- `s` consists of parentheses only `'()[]{}'`.

---

## Solution

- **Language**: Java
- **Runtime**: 3 ms
- **Memory**: 42.7 MB

---

*Pushed by [LeetSync](https://github.com/)*
