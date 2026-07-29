# Java Competitive Programming Template

Java template containing commonly used algorithms, data structures, and helper functions for faster implementation during coding contests.

---

# Classes

## `IO` — Fast Input Utilities
**Purpose:** Read input efficiently with minimal boilerplate.

| Function | Purpose |
|----------|---------|
| `next()` | Read the next space-separated token |
| `i()` | Read an integer |
| `l()` | Read a long |
| `line()` | Read an entire line |
| `iArr(n)` | Read an integer array of size `n` |
| `lArr(n)` | Read a long array of size `n` |
| `sArr(n)` | Read a string array of size `n` |

---

## `Mod` — Modular Arithmetic
**Purpose:** Perform arithmetic operations under modulo `1e9+7`.

| Function | Purpose |
|----------|---------|
| `add(a,b)` | Compute `(a + b) % MOD` |
| `sub(a,b)` | Compute `(a - b) % MOD` |
| `mul(a,b)` | Compute `(a × b) % MOD` |
| `inv(a)` | Find modular multiplicative inverse |
| `div(a,b)` | Compute `(a / b) % MOD` |

---

## `Mth` — Mathematical Utilities
**Purpose:** Frequently used mathematical algorithms.

| Function | Purpose |
|----------|---------|
| `gcd(a,b)` | Greatest Common Divisor |
| `lcm(a,b)` | Least Common Multiple |
| `pow(b,e,m)` | Fast modular exponentiation |
| `prime(n)` | Check if a number is prime |
| `sieve(n)` | Generate prime table using Sieve of Eratosthenes |

---

## `Arr` — Array Utilities
**Purpose:** Binary search and prefix/suffix preprocessing.

| Function | Purpose |
|----------|---------|
| `lb(arr,x)` | First index where value ≥ `x` |
| `ub(arr,x)` | First index where value > `x` |
| `pSum(arr)` | Compute prefix sums |
| `sSum(arr)` | Compute suffix sums |
| `pMin(arr)` | Prefix minimum array |
| `sMin(arr)` | Suffix minimum array |
| `pMax(arr)` | Prefix maximum array |
| `sMax(arr)` | Suffix maximum array |
| `pGcd(arr)` | Prefix GCD array |
| `sGcd(arr)` | Suffix GCD array |
| `swap(arr,i,j)` | Swap two elements in-place |
| `reverse(arr)` | Reverse array in-place |
| `shuffle(arr)` | Randomly shuffle array in-place (Fisher-Yates) |
| `rotate(arr,d)` | Rotate array left by `d` positions in-place |
| `pXor(arr)` | Prefix XOR array |
| `sXor(arr)` | Suffix XOR array |
| `diffArray(arr)` | Build difference array (O(1) range increments) |
| `fromDiffArray(diff,n)` | Rebuild original array from a difference array |
| `coordinateCompress(arr)` | Map each value to its rank |
| `frequencyMap(arr)` | Frequency map of array elements |
| `uniqueElements(arr)` | Sorted unique elements of array |

---

## `Stk` — Monotonic Stack
**Purpose:** Solve Next Greater Element type problems.

| Function | Purpose |
|----------|---------|
| `nge(arr)` | Next Greater Element values |
| `ngei(arr)` | Next Greater Element indices |

---

## `Grd` — Grid Algorithms
**Purpose:** Common utilities for grid traversal.

| Function | Purpose |
|----------|---------|
| `ok(r,c,R,C)` | Check whether a cell is inside the grid |
| `dfs(r,c,grid,vis)` | Perform Depth First Search |
| `bfs(r,c,grid,vis)` | Perform Breadth First Search |

---

## `DSU` — Disjoint Set Union
**Purpose:** Maintain connected components efficiently.

| Function | Purpose |
|----------|---------|
| `find(x)` | Find representative of a set |
| `union(a,b)` | Merge two disjoint sets |
| `same(a,b)` | Check if two nodes belong to the same set |

---

## `ST` — Segment Tree
**Purpose:** Efficient range query and point update operations.

| Function | Purpose |
|----------|---------|
| `upd(idx,val)` | Update value at an index |
| `q(l,r)` | Query range sum over `[l, r]` |

---

## `Gen` — Test Case Generator
**Purpose:** Generate random and edge-case test data.

| Function | Purpose |
|----------|---------|
| `i(min,max)` | Generate random integer |
| `l(min,max)` | Generate random long |
| `iArr(size,min,max)` | Generate random integer array |
| `edgeArr(size)` | Generate edge-case integer array |
| `str(len)` | Generate random lowercase string |

---

## `DBG` — Debug Utilities
**Purpose:** Print debugging information during development.

| Function | Purpose |
|----------|---------|
| `log(name,val)` | Print a variable with its label |
| `grid(name,grid)` | Print a 2D character grid |
| `msg(text)` | Print a custom debug message |
| `printArray(name,arr)` | Print an `int[]` or `long[]` with a label |
| `print2D(name,matrix)` | Print a 2D `int[][]` matrix, one row per line |
| `printList(name,list)` | Print a `List` with a label |
| `printMap(name,map)` | Print a `Map` with a label |
| `printSet(name,set)` | Print a `Set` with a label |
| `timerStart(name)` | Start a named timer |
| `timerEnd(name)` | Stop a named timer and print elapsed ms |

---

## `Bit` — Bit Manipulation Utilities
**Purpose:** Common bitwise tricks and helpers.

| Function | Purpose |
|----------|---------|
| `setBit(n,pos)` | Set the bit at a position |
| `clearBit(n,pos)` | Clear the bit at a position |
| `toggleBit(n,pos)` | Toggle the bit at a position |
| `getBit(n,pos)` | Get the bit value at a position |
| `updateBit(n,pos,val)` | Set bit at position to a specific 0/1 value |
| `isPowerOfTwo(n)` | Check if a number is a power of two |
| `isPowerOfFour(n)` | Check if a number is a power of four |
| `countSetBits(n)` | Count set bits (popcount) |
| `lowestSetBit(n)` | Get value of lowest set bit |
| `highestSetBit(n)` | Get value of highest set bit |
| `removeLowestSetBit(n)` | Remove the lowest set bit |
| `parity(n)` | Compute parity (1 if odd number of set bits) |
| `isOdd(n)` / `isEven(n)` | Check odd/even via bitwise AND |
| `swapOddEvenBits(n)` | Swap odd and even positioned bits |
| `reverseBits(n)` | Reverse bits of a 32-bit integer |
| `xorTillN(n)` | XOR of all numbers from 1 to `n` |
| `nextPowerOfTwo(n)` | Next power of two ≥ `n` |
| `toBinary(n)` | Convert decimal to binary string |
| `binaryToDecimal(s)` | Convert binary string to decimal |
| `rotateLeft(n,d)` / `rotateRight(n,d)` | Rotate bits of a 32-bit integer |

---

## `Str` — String Algorithms
**Purpose:** Common string algorithms for pattern matching and manipulation.

| Function | Purpose |
|----------|---------|
| `reverse(s)` | Reverse a string |
| `palindrome(s)` | Check whether a string is a palindrome |
| `frequency(s)` | Character frequency map (`int[26]`) |
| `sortCharacters(s)` | Sort characters of a string |
| `compress(s)` | Run-length encode a string |
| `anagram(s1,s2)` | Check if two strings are anagrams |
| `computeLPS(pat)` | Compute LPS (failure function) array for KMP |
| `KMP(text,pat)` | Knuth-Morris-Pratt pattern search |
| `ZAlgorithm(s)` | Compute Z-array |
| `rollingHash(s)` | Build rolling hash prefix array |
| `powers(n)` | Precompute base powers for rolling hash |
| `substrHash(h,pw,l,r)` | Query hash of substring `[l, r]` |
| `RabinKarp(text,pat)` | Rabin-Karp pattern search using rolling hash |
| `longestPrefixSuffix(s)` | Longest prefix that is also a suffix |

---

## `Graph` — Graph Algorithms
**Purpose:** Standard graph traversal, shortest path, MST and ordering algorithms.

| Function | Purpose |
|----------|---------|
| `build(n,edges,directed)` | Build adjacency list from edge list |
| `BFS(src,adj)` | Breadth-First Search distances from source |
| `DFS(src,adj)` | Depth-First Search visited order |
| `Dijkstra(src,adj)` | Dijkstra's shortest path (non-negative weights) |
| `BellmanFord(src,n,edges)` | Bellman-Ford shortest path, detects negative cycles |
| `FloydWarshall(mat)` | All-pairs shortest path |
| `topoKahn(n,adj)` | Topological sort (Kahn's BFS-based algorithm) |
| `topoDFS(n,adj)` | Topological sort (DFS-based) |
| `cycleUndirected(n,adj)` | Detect cycle in an undirected graph |
| `cycleDirected(n,adj)` | Detect cycle in a directed graph |
| `isBipartite(n,adj)` | Check whether a graph is bipartite |
| `KruskalMST(n,edges)` | Kruskal's Minimum Spanning Tree (via DSU) |
| `PrimMST(n,adj)` | Prim's Minimum Spanning Tree |

---

## `Tree` — Tree Algorithms (LCA / Binary Lifting)
**Purpose:** Rooted tree preprocessing for ancestor and range queries.

| Function | Purpose |
|----------|---------|
| `new Tree(n,adj,root)` | Build binary lifting / Euler Tour structure |
| `kthAncestor(node,k)` | Find kth ancestor of a node |
| `LCA(a,b)` | Find Lowest Common Ancestor of two nodes |
| `isAncestor(u,v)` | Check whether `u` is an ancestor of `v` |

---

## `Fenwick` — Binary Indexed Tree
**Purpose:** Efficient prefix sum queries with point updates.

| Function | Purpose |
|----------|---------|
| `new Fenwick(size)` | Initialize an empty Fenwick Tree |
| `build(arr)` | Build tree from an initial array |
| `update(idx,delta)` | Add value to index (1-indexed) |
| `prefixQuery(idx)` | Prefix sum `[1, idx]` |
| `rangeQuery(l,r)` | Range sum `[l, r]` (1-indexed) |

---

## `STAdv` — Segment Tree with Lazy Propagation
**Purpose:** Advanced segment tree supporting range sum/min/max with range updates. (The original `ST` class is preserved separately for point-update/range-sum use cases.)

| Function | Purpose |
|----------|---------|
| `new STAdv(arr)` | Build tree supporting sum/min/max with lazy propagation |
| `rangeUpdate(l,r,val)` | Add value to every element in range `[l, r]` |
| `rangeSum(l,r)` | Query range sum |
| `rangeMin(l,r)` | Query range minimum |
| `rangeMax(l,r)` | Query range maximum |

---

## `Trie` — Prefix Tree
**Purpose:** Efficient storage and lookup of strings by prefix.

| Function | Purpose |
|----------|---------|
| `insert(word)` | Insert a lowercase word |
| `search(word)` | Check whether an exact word exists |
| `startsWith(prefix)` | Check whether any word starts with the given prefix |
| `delete(word)` | Delete a word if present |

---

## `NT` — Number Theory Utilities
**Purpose:** Combinatorics, factorization, and multiplicative-function helpers.

| Function | Purpose |
|----------|---------|
| `factorial(n)` | Precompute factorials mod `MOD` up to `n` |
| `factorialMod(n)` | Compute `n! % MOD` (no precompute) |
| `inverseFactorial(fact)` | Precompute inverse factorials mod `MOD` |
| `nCr(fact,invFact,n,r)` | Compute `nCr % MOD` |
| `nPr(fact,invFact,n,r)` | Compute `nPr % MOD` |
| `SPF(n)` | Smallest Prime Factor table (linear sieve) |
| `sieve(n)` | Prime table (delegates to `Mth.sieve`) |
| `primeFactors(spf,n)` / `primeFactors(n)` | Prime factorization (with or without SPF table) |
| `divisors(n)` | All divisors of `n` in O(√N) |
| `eulerTotient(n)` | Euler's Totient function `φ(n)` |
| `mobius(n)` | Möbius function values up to `n` |

---

## `Algo` — Common Algorithm Templates
**Purpose:** Frequently reused algorithmic patterns.

| Function | Purpose |
|----------|---------|
| `kadane(arr)` | Maximum subarray sum |
| `slidingWindow(arr,k)` | Max sum of any window of size `k` |
| `twoPointer(sortedArr,target)` | Check if a pair sums to target (sorted array) |
| `mergeIntervals(intervals)` | Merge overlapping intervals |
| `nextPermutation(arr)` | Rearrange into next lexicographic permutation |
| `dutchFlag(arr)` | Sort array of 0s, 1s, 2s in-place |
| `monotonicQueueMax(arr,k)` | Sliding window maximums via monotonic deque |
| `prefixSum(arr)` | Prefix sum array (delegates to `Arr.pSum`) |
| `prefixXor(arr)` | Prefix XOR array |
| `differenceArray(arr)` | Difference array for O(1) range updates |

---

## `Matrix` — Matrix Transformations
**Purpose:** Common 2D matrix transformations.

| Function | Purpose |
|----------|---------|
| `transpose(m)` | Transpose a matrix |
| `rotate90(m)` | Rotate matrix 90° clockwise |
| `rotate180(m)` | Rotate matrix 180° |
| `rotate270(m)` | Rotate matrix 270° clockwise (90° CCW) |
| `reverseRows(m)` | Reverse the order of rows |
| `reverseColumns(m)` | Reverse the order of columns |
| `copy(m)` | Deep copy a matrix |

---

## `Geo` — 2D Geometry Utilities
**Purpose:** Basic computational geometry primitives.

| Function | Purpose |
|----------|---------|
| `distance(x1,y1,x2,y2)` | Euclidean distance between two points |
| `orientation(p,q,r)` | Orientation of ordered triplet (collinear/CW/CCW) |
| `cross(o,a,b)` | 2D cross product of vectors OA and OB |
| `dot(o,a,b)` | 2D dot product of vectors OA and OB |

---

## `DS` — Common Data Structures
**Purpose:** Lightweight generic container holders for tuples, edges, and graph search states.

| Type | Purpose |
|------|---------|
| `Pair<A,B>` | Ordered pair, comparable by first then second |
| `Triplet<A,B,C>` | Ordered triplet, comparable field-by-field |
| `Quadruple<A,B,C,D>` | Ordered quadruple, comparable field-by-field |
| `Edge` | Weighted graph edge, comparable by weight (MST/Dijkstra) |
| `Node` | Generic tree/graph node with children list |
| `State` | Search state (node, cost), comparable by cost (for `PriorityQueue`) |

---

## `Const` — Common Constants
**Purpose:** Frequently used competitive programming constants.

| Constant | Purpose |
|----------|---------|
| `INF` / `NEG_INF` | Large sentinel values for infinity |
| `MOD` / `MOD2` | Common moduli (`1e9+7`, `998244353`) |
| `EPS` | Floating-point epsilon |
| `PI` | Value of π |
| `dx`, `dy` | 4-directional move offsets (up/down/left/right) |
| `dx8`, `dy8` | 8-directional move offsets (includes diagonals) |
| `knightDx`, `knightDy` | Knight moves on a chessboard |

---

## `BS` — Binary/Ternary Search Utilities
**Purpose:** Generic binary/ternary search templates, including search-on-answer.

| Function | Purpose |
|----------|---------|
| `lowerBound(arr,x)` | First index where element ≥ `x` (long array) |
| `upperBound(arr,x)` | First index where element > `x` (long array) |
| `firstTrue(lo,hi,pred)` | Smallest value where a monotonic predicate is true |
| `lastTrue(lo,hi,pred)` | Largest value where a monotonic predicate is still true |
| `searchOnAnswer(lo,hi,feasible)` | Binary search on answer (alias of `firstTrue`) |
| `ternarySearch(lo,hi,f)` | Ternary search for max of a unimodal function |

---

# Debug Mode

```java
public static final boolean DEBUG = true;
```

Set `DEBUG = false` before submitting your solution.

---

# Quick Example

```java
int[] a = IO.iArr(n);

long g = Mth.gcd(a, b);

int pos = Arr.lb(sortedArray, x);

DSU dsu = new DSU(n);
dsu.union(u, v);

ST seg = new ST(values);
long sum = seg.q(l, r);

long ans = Mod.mul(x, y);

// New utilities
long[] dist = Graph.Dijkstra(src, adjList);
long lca = new Tree(n, adj, 0).LCA(u, v);
Fenwick bit = new Fenwick(n);
bit.update(1, 5);
List<Integer> matches = Str.KMP(text, pattern);
long comb = NT.nCr(fact, invFact, n, r);
long best = Algo.kadane(arr);
```
