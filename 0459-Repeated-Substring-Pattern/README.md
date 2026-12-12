# [459. Repeated Substring Pattern](https://leetcode.com/problems/repeated-substring-pattern/)

**Difficulty**: 🟢 Easy  
**Tags**: String, String Matching, Z Algorithm, Knuth–Morris–Pratt Algorithm

---

## Problem Description

Given a string `s`, check if it can be constructed by taking a substring of it and appending multiple copies of the substring together.

 

Example 1:

**Input:** s = "abab"
**Output:** true
**Explanation:** It is the substring "ab" twice.

Example 2:

**Input:** s = "aba"
**Output:** false

Example 3:

**Input:** s = "abcabcabcabc"
**Output:** true
**Explanation:** It is the substring "abc" four times or the substring "abcabc" twice.

 

**Constraints:**

	- `1 <= s.length <= 104`

	- `s` consists of lowercase English letters.

---

## Solution

- **Language**: Java
- **Runtime**: 76 ms
- **Memory**: 46.6 MB

---

*Pushed by [LeetSync](https://github.com/)*
