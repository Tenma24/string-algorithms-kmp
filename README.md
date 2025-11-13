# REPORT: KMP STRING MATCHING ALGORITHM

## 1. Introduction
The string matching problem aims to find all occurrences of a pattern P within a text T.
It is widely used in text editors, DNA sequence search, spam filtering, and plagiarism detection.

In this project, I implemented the Knuth–Morris–Pratt algorithm in Java.  
KMP is efficient because it avoids redundant comparisons and operates in O(n + m) time.


## 2. Algorithm Description
KMP consists of two main stages:

### 2.1 LPS Array Computation
Longest Prefix Suffix is an array where:
- LPS[i] = length of the longest proper prefix of pattern[0..i]
  which is also a suffix.

Example: for pattern "AAACAAAA":
LPS = [0,1,2,0,1,2,3,3]

This preprocessing allows skipping unnecessary comparisons during matching.

### 2.2 Pattern Matching
We scan the text with index i and pattern with index j.
- If characters match → advance both.
- If the full pattern is matched → record the index.
- If mismatch:
    - If j > 0 → fallback to LPS[j-1]
    - Else → move i forward

This prevents re-checking previously matched characters.



## 3. Implementation
The project contains two core Java classes:

### KMPMatcher.java
- `computeLPS(pattern)` builds the LPS array.
- `search(text, pattern)` performs KMP search and returns all match positions.

### Main.java
Runs three predefined tests:  
short, medium, and long strings.

The project also includes sample inputs, outputs, and documentation.


## 4. Testing Results

### Short Test
Text: "ababa"  
Pattern: "aba"  
Output: `[0, 2]`  
Pattern appears two times.

### Medium Test
Text: "the quick brown fox jumps over the lazy dog"  
Pattern: "the"  
Output: `[0, 31]`

### Long Test
Text: large repetitive string  
Pattern: "aaaaaab"  
Output: `[0, 7, 14, 22, 30, 37, 44]`

KMP processed the long string efficiently and without slowdown.



## 5. Complexity Analysis

### Time Complexity
- LPS computation: **O(m)**
- Pattern searching: **O(n)**
- Total: **O(n + m)**

KMP never moves backward in the text, making it deterministic and efficient.

### Space Complexity
- LPS array: **O(m)**
- No additional memory is required.



## 6. Conclusion
I implemented the KMP algorithm, tested it on multiple input sizes, and analyzed its performance.
The algorithm demonstrated high efficiency even on long strings.  
Its deterministic O(n + m) behavior makes it ideal for exact string matching tasks.

