import java.io.*;
import java.util.*;

class Main{

    public static final boolean DEBUG = true;

    // Modular Arithmetic Utilities (Class: Mod)
    // Purpose: Perform arithmetic operations under a fixed modulo
    // Time Complexity: O(1) for add/sub/mul, O(log MOD) for inv/div
    // Typical Use Cases: Counting problems, combinatorics, DP under modulo
    static class Mod {
        public static final long MOD = 1_000_000_007L;

        // Purpose: Modular Addition (a + b) % MOD | Input: long valA, long valB | Output: long
        public static long add(long a, long b) { long res = (a % MOD + b % MOD + MOD) % MOD; DBG.log("Mod.add (" + a + "+" + b + ")", res); return res; }
        // Purpose: Modular Subtraction (a - b) % MOD | Input: long valA, long valB | Output: long
        public static long sub(long a, long b) { long res = (a % MOD - b % MOD + MOD) % MOD; DBG.log("Mod.sub (" + a + "-" + b + ")", res); return res; }
        // Purpose: Modular Multiplication (a * b) % MOD | Input: long valA, long valB | Output: long
        public static long mul(long a, long b) { long res = ((a % MOD) * (b % MOD)) % MOD; DBG.log("Mod.mul (" + a + "*" + b + ")", res); return res; }
        // Purpose: Modular Inverse via Fermat's Little Theorem (a^(MOD-2) % MOD) | Input: long val | Output: long
        public static long inv(long a) { long res = Mth.pow(a, MOD - 2, MOD); DBG.log("Mod.inv (" + a + ")", res); return res; }
        // Purpose: Modular Division (a / b) % MOD via Fermat's Little Theorem | Input: long valA, long valB | Output: long
        public static long div(long a, long b) { long res = mul(a, inv(b)); DBG.log("Mod.div (" + a + "/" + b + ")", res); return res; }
    }

    // Debug Utilities (Class: DBG)
    // Purpose: Print labelled debug information during development
    // Time Complexity: O(size of data) per print call
    // Typical Use Cases: Tracing variable values, timing code sections, visual grid/array inspection
    static class DBG {
        // Purpose: Log variable name and value | Input: String label, Object val | Output: void
        public static void log(String label, Object val) { if (DEBUG) System.err.println("[DEBUG] " + label + " = " + (val instanceof int[] ? Arrays.toString((int[]) val) : val instanceof long[] ? Arrays.toString((long[]) val) : val instanceof Object[] ? Arrays.deepToString((Object[]) val) : val)); }
        // Purpose: Print 2D char matrix | Input: String label, char[][] grid | Output: void
        public static void grid(String label, char[][] g) { if (!DEBUG) return; System.err.println("[DEBUG GRID] " + label + ":"); for (char[] r : g) System.err.println("  " + new String(r)); }
        // Purpose: Log execution milestone | Input: String infoMessage | Output: void
        public static void msg(String info) { if (DEBUG) System.err.println("[DEBUG LOG] " + info); }

        // --- ADDITIONAL DEBUG PRINTING & TIMER UTILITIES ---
        private static final Map<String, Long> timers = new HashMap<>();
        // Purpose: Print a 1D array with a label | Input: String label, int[] array | Output: void
        public static void printArray(String label, int[] a) { if (DEBUG) System.err.println("[DEBUG ARR] " + label + " = " + Arrays.toString(a)); }
        // Purpose: Print a 1D long array with a label | Input: String label, long[] array | Output: void
        public static void printArray(String label, long[] a) { if (DEBUG) System.err.println("[DEBUG ARR] " + label + " = " + Arrays.toString(a)); }
        // Purpose: Print a 2D array with a label, one row per line | Input: String label, int[][] matrix | Output: void
        public static void print2D(String label, int[][] m) { if (!DEBUG) return; System.err.println("[DEBUG 2D] " + label + ":"); for (int[] row : m) System.err.println("  " + Arrays.toString(row)); }
        // Purpose: Print a List with a label | Input: String label, List<?> list | Output: void
        public static void printList(String label, List<?> list) { if (DEBUG) System.err.println("[DEBUG LIST] " + label + " = " + list); }
        // Purpose: Print a Map with a label | Input: String label, Map<?,?> map | Output: void
        public static void printMap(String label, Map<?, ?> map) { if (DEBUG) System.err.println("[DEBUG MAP] " + label + " = " + map); }
        // Purpose: Print a Set with a label | Input: String label, Set<?> set | Output: void
        public static void printSet(String label, Set<?> set) { if (DEBUG) System.err.println("[DEBUG SET] " + label + " = " + set); }
        // Purpose: Start a named timer | Input: String timerName | Output: void
        public static void timerStart(String name) { if (DEBUG) { timers.put(name, System.nanoTime()); System.err.println("[DEBUG TIMER] " + name + " started"); } }
        // Purpose: Stop a named timer and print elapsed milliseconds | Input: String timerName | Output: void
        public static void timerEnd(String name) { if (!DEBUG) return; Long start = timers.remove(name); if (start == null) { System.err.println("[DEBUG TIMER] " + name + " was never started"); return; } double ms = (System.nanoTime() - start) / 1_000_000.0; System.err.println("[DEBUG TIMER] " + name + " took " + ms + " ms"); }
    }

    // Edge Case & Test Case Generator (Class: Gen)
    // Purpose: Generate random and edge-case test data for stress testing
    // Time Complexity: O(size) for array/string generation
    // Typical Use Cases: Stress testing, brute-force comparison, fuzzing solutions
    static class Gen {
        private static final Random rnd = new Random();
        // Purpose: Generate random integer in range | Input: int minVal, int maxVal | Output: int
        public static int i(int min, int max) { int val = min + rnd.nextInt(max - min + 1); DBG.log("Gen.i [" + min + "," + max + "]", val); return val; }
        // Purpose: Generate random long in range | Input: long minVal, long maxVal | Output: long
        public static long l(long min, long max) { long val = min + (long)(rnd.nextDouble() * (max - min + 1)); DBG.log("Gen.l [" + min + "," + max + "]", val); return val; }
        // Purpose: Generate random integer array | Input: int size, int minVal, int maxVal | Output: int[]
        public static int[] iArr(int sz, int min, int max) { int[] a = new int[sz]; for (int k = 0; k < sz; k++) a[k] = i(min, max); DBG.log("Gen.iArr", a); return a; }
        // Purpose: Generate edge-case array (0, 1, -1, INT_MAX, INT_MIN) | Input: int size | Output: int[]
        public static int[] edgeArr(int sz) { int[] a = new int[sz]; int[] pool = {0, 1, -1, Integer.MAX_VALUE, Integer.MIN_VALUE}; for (int k = 0; k < sz; k++) a[k] = pool[rnd.nextInt(pool.length)]; DBG.log("Gen.edgeArr", a); return a; }
        // Purpose: Generate random lowercase English string | Input: int length | Output: String
        public static String str(int len) { StringBuilder sb = new StringBuilder(); for (int k = 0; k < len; k++) sb.append((char)('a' + rnd.nextInt(26))); String res = sb.toString(); DBG.log("Gen.str", res); return res; }
    }

    // Fast Input Reader (Class: IO)
    // Purpose: Read input efficiently with minimal boilerplate
    // Time Complexity: O(1) amortized per token
    // Typical Use Cases: Competitive programming stdin parsing
    static class IO {
        private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        private static StringTokenizer st;

        // Purpose: Read next space-separated token | Input: none | Output: String
        public static String next() { while (st == null || !st.hasMoreTokens()) { try { String line = br.readLine(); if (line == null) return null; st = new StringTokenizer(line); } catch (IOException e) { e.printStackTrace(); } } String res = st.nextToken(); DBG.log("IO.next", res); return res; }
        // Purpose: Read next integer | Input: none | Output: int
        public static int i() { int val = Integer.parseInt(next()); DBG.log("IO.i", val); return val; }
        // Purpose: Read next long integer | Input: none | Output: long
        public static long l() { long val = Long.parseLong(next()); DBG.log("IO.l", val); return val; }
        // Purpose: Read full remaining line | Input: none | Output: String
        public static String line() { try { String res = br.readLine(); DBG.log("IO.line", res); return res; } catch (IOException e) { e.printStackTrace(); return null; } }
        // Purpose: Read 1D integer array | Input: int size | Output: int[]
        public static int[] iArr(int sz) { int[] a = new int[sz]; for (int k = 0; k < sz; k++) a[k] = i(); DBG.log("IO.iArr", a); return a; }
        // Purpose: Read 1D long array | Input: int size | Output: long[]
        public static long[] lArr(int sz) { long[] a = new long[sz]; for (int k = 0; k < sz; k++) a[k] = l(); DBG.log("IO.lArr", a); return a; }
        // Purpose: Read 1D string array | Input: int size | Output: String[]
        public static String[] sArr(int sz) { String[] a = new String[sz]; for (int k = 0; k < sz; k++) a[k] = next(); DBG.log("IO.sArr", a); return a; }
    }

    // Monotonic Stack Utilities (Class: Stk)
    // Purpose: Solve Next Greater/Smaller Element style problems
    // Time Complexity: O(N)
    // Typical Use Cases: Histogram problems, span problems, stock span
    static class Stk {
        // Purpose: Find Next Greater Element values | Input: int[] array | Output: int[]
        public static int[] nge(int[] a) { DBG.log("Stk.nge Input", a); int n = a.length, res[] = new int[n]; Arrays.fill(res, -1); Deque<Integer> st = new ArrayDeque<>(); for (int k = n - 1; k >= 0; k--) { while (!st.isEmpty() && st.peek() <= a[k]) st.pop(); if (!st.isEmpty()) res[k] = st.peek(); st.push(a[k]); } DBG.log("Stk.nge Result", res); return res; }
        // Purpose: Find Next Greater Element indices | Input: int[] array | Output: int[]
        public static int[] ngei(int[] a) { DBG.log("Stk.ngei Input", a); int n = a.length, res[] = new int[n]; Arrays.fill(res, -1); Deque<Integer> st = new ArrayDeque<>(); for (int k = n - 1; k >= 0; k--) { while (!st.isEmpty() && a[st.peek()] <= a[k]) st.pop(); if (!st.isEmpty()) res[k] = st.peek(); st.push(k); } DBG.log("Stk.ngei Result", res); return res; }
    }

    // Grid Traversal Utilities (Class: Grd)
    // Purpose: Common utilities for grid/matrix traversal
    // Time Complexity: O(R*C)
    // Typical Use Cases: Flood fill, island counting, maze solving
    static class Grd {
        private static final int[] dR = {-1, 1, 0, 0}, dC = {0, 0, -1, 1};

        // Purpose: Check if grid cell coordinates are valid | Input: int row, int col, int maxRows, int maxCols | Output: boolean
        public static boolean ok(int r, int c, int R, int C) { boolean valid = r >= 0 && r < R && c >= 0 && c < C; DBG.log("Grd.ok (" + r + "," + c + ")", valid); return valid; }
        // Purpose: 4-directional Depth-First Search on grid | Input: int row, int col, char[][] grid, boolean[][] visited | Output: void
        public static void dfs(int r, int c, char[][] g, boolean[][] vis) { vis[r][c] = true; DBG.log("Grd.dfs Visit", r + "," + c); for (int k = 0; k < 4; k++) { int nR = r + dR[k], nC = c + dC[k]; if (ok(nR, nC, g.length, g[0].length) && !vis[nR][nC] && g[nR][nC] != '#') dfs(nR, nC, g, vis); } }
        // Purpose: 4-directional Breadth-First Search on grid | Input: int startRow, int startCol, char[][] grid, boolean[][] visited | Output: void
        public static void bfs(int sR, int sC, char[][] g, boolean[][] vis) { Queue<int[]> q = new ArrayDeque<>(); q.add(new int[]{sR, sC}); vis[sR][sC] = true; DBG.log("Grd.bfs Start", sR + "," + sC); while (!q.isEmpty()) { int[] cur = q.poll(); DBG.log("Grd.bfs Cell", cur[0] + "," + cur[1]); for (int k = 0; k < 4; k++) { int nR = cur[0] + dR[k], nC = cur[1] + dC[k]; if (ok(nR, nC, g.length, g[0].length) && !vis[nR][nC] && g[nR][nC] != '#') { vis[nR][nC] = true; q.add(new int[]{nR, nC}); } } } }
    }

    // Disjoint Set Union (Class: DSU)
    // Purpose: Maintain connected components efficiently
    // Time Complexity: O(alpha(N)) amortized per operation
    // Typical Use Cases: Kruskal's MST, connectivity queries, offline union queries
    static class DSU {
        private final int[] p, sz;

        // Purpose: Initialize DSU structure | Input: int nodeCount | Output: DSU instance
        public DSU(int n) { p = new int[n]; sz = new int[n]; for (int k = 0; k < n; k++) { p[k] = k; sz[k] = 1; } DBG.msg("DSU.Init with size " + n); }
        // Purpose: Find set representative with path compression | Input: int node | Output: int
        public int find(int k) { int root = p[k] == k ? k : (p[k] = find(p[k])); DBG.log("DSU.find (" + k + ")", root); return root; }
        // Purpose: Union two sets by size | Input: int nodeA, int nodeB | Output: boolean
        public boolean union(int a, int b) { int rA = find(a), rB = find(b); if (rA == rB) { DBG.log("DSU.union Redundant", a + "-" + b); return false; } if (sz[rA] < sz[rB]) { int t = rA; rA = rB; rB = t; } p[rB] = rA; sz[rA] += sz[rB]; DBG.log("DSU.union Merged", a + " into " + b); return true; }
        // Purpose: Check if two nodes belong to same set | Input: int nodeA, int nodeB | Output: boolean
        public boolean same(int a, int b) { boolean res = find(a) == find(b); DBG.log("DSU.same (" + a + "," + b + ")", res); return res; }
    }

    // Segment Tree for Range Sum (Class: ST)
    // Purpose: Efficient point update and range sum query
    // Time Complexity: O(log N) per update/query, O(N) build
    // Typical Use Cases: Range sum queries with point updates
    static class ST {
        private final int n; private final long[] t;

        // Purpose: Build Segment Tree from initial array | Input: long[] array | Output: ST instance
        public ST(long[] a) { this.n = a.length; this.t = new long[4 * n]; DBG.log("ST.Init Input", a); build(a, 0, 0, n - 1); }
        private void build(long[] a, int node, int s, int e) { if (s == e) { t[node] = a[s]; return; } int m = (s + e) / 2; build(a, 2 * node + 1, s, m); build(a, 2 * node + 2, m + 1, e); t[node] = t[2 * node + 1] + t[2 * node + 2]; }
        // Purpose: Perform point update | Input: int targetIndex, long newValue | Output: void
        public void upd(int idx, long val) { DBG.log("ST.upd Idx " + idx, val); upd(0, 0, n - 1, idx, val); }
        private void upd(int node, int s, int e, int idx, long val) { if (s == e) { t[node] = val; return; } int m = (s + e) / 2; if (s <= idx && idx <= m) upd(2 * node + 1, s, m, idx, val); else upd(2 * node + 2, m + 1, e, idx, val); t[node] = t[2 * node + 1] + t[2 * node + 2]; }
        // Purpose: Query range sum [left, right] | Input: int leftIndex, int rightIndex | Output: long
        public long q(int l, int r) { long res = q(0, 0, n - 1, l, r); DBG.log("ST.q [" + l + "," + r + "]", res); return res; }
        private long q(int node, int s, int e, int l, int r) { if (r < s || e < l) return 0; if (l <= s && e <= r) return t[node]; int m = (s + e) / 2; return q(2 * node + 1, s, m, l, r) + q(2 * node + 2, m + 1, e, l, r); }
    }

    // Math Utilities (Class: Mth)
    // Purpose: Frequently used mathematical algorithms
    // Time Complexity: O(log N) for gcd/pow, O(N log log N) for sieve
    // Typical Use Cases: GCD/LCM, modular exponentiation, primality testing
    static class Mth {
        // Purpose: Compute Greatest Common Divisor | Input: long firstNum, long secondNum | Output: long
        public static long gcd(long a, long b) { long res = b == 0 ? a : gcd(b, a % b); DBG.log("Mth.gcd (" + a + "," + b + ")", res); return res; }
        // Purpose: Compute Least Common Multiple | Input: long firstNum, long secondNum | Output: long
        public static long lcm(long a, long b) { long res = (a / gcd(a, b)) * b; DBG.log("Mth.lcm (" + a + "," + b + ")", res); return res; }
        // Purpose: Compute modular exponentiation (base^exp % mod) | Input: long baseNum, long exponent, long modulo | Output: long
        public static long pow(long b, long e, long m) { long res = 1, origB = b, origE = e; b %= m; while (e > 0) { if ((e & 1) == 1) res = (res * b) % m; b = (b * b) % m; e >>= 1; } DBG.log("Mth.pow (" + origB + "^" + origE + "%" + m + ")", res); return res; }
        // Purpose: Test primality in O(sqrt(N)) | Input: long number | Output: boolean
        public static boolean prime(long n) { if (n <= 1) { DBG.log("Mth.prime (" + n + ")", false); return false; } if (n <= 3) { DBG.log("Mth.prime (" + n + ")", true); return true; } if (n % 2 == 0 || n % 3 == 0) { DBG.log("Mth.prime (" + n + ")", false); return false; } for (long k = 5; k * k <= n; k += 6) if (n % k == 0 || n % (k + 2) == 0) { DBG.log("Mth.prime (" + n + ")", false); return false; } DBG.log("Mth.prime (" + n + ")", true); return true; }
        // Purpose: Generate prime table using Sieve of Eratosthenes | Input: int maxLimit | Output: boolean[]
        public static boolean[] sieve(int n) { boolean[] isP = new boolean[n + 1]; Arrays.fill(isP, true); if (n >= 0) isP[0] = false; if (n >= 1) isP[1] = false; for (int p = 2; p * p <= n; p++) if (isP[p]) for (int k = p * p; k <= n; k += p) isP[k] = false; DBG.msg("Mth.sieve Completed for N=" + n); return isP; }
    }

    // Array Binary Search & Prefix/Suffix Utilities (Class: Arr)
    // Purpose: Binary search and prefix/suffix preprocessing helpers
    // Time Complexity: O(log N) for binary search, O(N) for prefix/suffix builds
    // Typical Use Cases: Range preprocessing, searching sorted arrays
    static class Arr {
        // Purpose: Find lower bound index (first index where element >= target) | Input: int[] sortedArray, int targetValue | Output: int
        public static int lb(int[] a, int x) { int l = 0, h = a.length; while (l < h) { int m = (l + h) / 2; if (a[m] >= x) h = m; else l = m + 1; } DBG.log("Arr.lb for " + x, l); return l; }
        // Purpose: Find upper bound index (first index where element > target) | Input: int[] sortedArray, int targetValue | Output: int
        public static int ub(int[] a, int x) { int l = 0, h = a.length; while (l < h) { int m = (l + h) / 2; if (a[m] > x) h = m; else l = m + 1; } DBG.log("Arr.ub for " + x, l); return l; }

        // --- PREFIX / SUFFIX UTILITIES ---
        // Purpose: Compute 1-indexed Prefix Sum array | Input: int[] array | Output: long[]
        public static long[] pSum(int[] a) { int n = a.length; long[] p = new long[n + 1]; for (int k = 0; k < n; k++) p[k + 1] = p[k] + a[k]; DBG.log("Arr.pSum Result", p); return p; }
        // Purpose: Compute Suffix Sum array | Input: int[] array | Output: long[]
        public static long[] sSum(int[] a) { int n = a.length; long[] s = new long[n + 1]; for (int k = n - 1; k >= 0; k--) s[k] = s[k + 1] + a[k]; DBG.log("Arr.sSum Result", s); return s; }
        // Purpose: Compute Prefix Minimums | Input: int[] array | Output: int[]
        public static int[] pMin(int[] a) { int n = a.length, p[] = new int[n]; if (n == 0) return p; p[0] = a[0]; for (int k = 1; k < n; k++) p[k] = Math.min(p[k - 1], a[k]); DBG.log("Arr.pMin Result", p); return p; }
        // Purpose: Compute Suffix Minimums | Input: int[] array | Output: int[]
        public static int[] sMin(int[] a) { int n = a.length, s[] = new int[n]; if (n == 0) return s; s[n - 1] = a[n - 1]; for (int k = n - 2; k >= 0; k--) s[k] = Math.min(s[k + 1], a[k]); DBG.log("Arr.sMin Result", s); return s; }
        // Purpose: Compute Prefix Maximums | Input: int[] array | Output: int[]
        public static int[] pMax(int[] a) { int n = a.length, p[] = new int[n]; if (n == 0) return p; p[0] = a[0]; for (int k = 1; k < n; k++) p[k] = Math.max(p[k - 1], a[k]); DBG.log("Arr.pMax Result", p); return p; }
        // Purpose: Compute Suffix Maximums | Input: int[] array | Output: int[]
        public static int[] sMax(int[] a) { int n = a.length, s[] = new int[n]; if (n == 0) return s; s[n - 1] = a[n - 1]; for (int k = n - 2; k >= 0; k--) s[k] = Math.max(s[k + 1], a[k]); DBG.log("Arr.sMax Result", s); return s; }
        // Purpose: Compute Prefix GCDs | Input: int[] array | Output: long[]
        public static long[] pGcd(int[] a) { int n = a.length; long[] p = new long[n]; if (n == 0) return p; p[0] = a[0]; for (int k = 1; k < n; k++) p[k] = Mth.gcd(p[k - 1], a[k]); DBG.log("Arr.pGcd Result", p); return p; }
        // Purpose: Compute Suffix GCDs | Input: int[] array | Output: long[]
        public static long[] sGcd(int[] a) { int n = a.length; long[] s = new long[n]; if (n == 0) return s; s[n - 1] = a[n - 1]; for (int k = n - 2; k >= 0; k--) s[k] = Mth.gcd(s[k + 1], a[k]); DBG.log("Arr.sGcd Result", s); return s; }

        // --- ADDITIONAL ARRAY UTILITIES ---
        // Purpose: Swap two elements of an array in-place | Input: int[] array, int indexI, int indexJ | Output: void
        public static void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; DBG.log("Arr.swap (" + i + "," + j + ")", a); }
        // Purpose: Reverse an array in-place | Input: int[] array | Output: void
        public static void reverse(int[] a) { for (int l = 0, r = a.length - 1; l < r; l++, r--) swap(a, l, r); DBG.log("Arr.reverse Result", a); }
        // Purpose: Randomly shuffle an array in-place (Fisher-Yates) | Input: int[] array | Output: void
        public static void shuffle(int[] a) { Random rnd = new Random(); for (int k = a.length - 1; k > 0; k--) swap(a, k, rnd.nextInt(k + 1)); DBG.log("Arr.shuffle Result", a); }
        // Purpose: Rotate an array left by d positions in-place | Input: int[] array, int shift | Output: void
        public static void rotate(int[] a, int d) { int n = a.length; if (n == 0) return; d = ((d % n) + n) % n; reverseRange(a, 0, d - 1); reverseRange(a, d, n - 1); reverseRange(a, 0, n - 1); DBG.log("Arr.rotate by " + d, a); }
        private static void reverseRange(int[] a, int l, int r) { while (l < r) { int t = a[l]; a[l] = a[r]; a[r] = t; l++; r--; } }
        // Purpose: Compute prefix XOR array (prefix[i] = XOR of a[0..i-1]) | Input: int[] array | Output: long[]
        public static long[] pXor(int[] a) { int n = a.length; long[] p = new long[n + 1]; for (int k = 0; k < n; k++) p[k + 1] = p[k] ^ a[k]; DBG.log("Arr.pXor Result", p); return p; }
        // Purpose: Compute suffix XOR array | Input: int[] array | Output: long[]
        public static long[] sXor(int[] a) { int n = a.length; long[] s = new long[n + 1]; for (int k = n - 1; k >= 0; k--) s[k] = s[k + 1] ^ a[k]; DBG.log("Arr.sXor Result", s); return s; }
        // Purpose: Build a difference array supporting O(1) range increments | Input: int[] array | Output: long[] diff
        public static long[] diffArray(int[] a) { int n = a.length; long[] d = new long[n + 1]; if (n > 0) d[0] = a[0]; for (int k = 1; k < n; k++) d[k] = a[k] - a[k - 1]; DBG.log("Arr.diffArray Result", d); return d; }
        // Purpose: Rebuild the original array from a difference array via prefix sum | Input: long[] diffArray, int size | Output: long[] original
        public static long[] fromDiffArray(long[] d, int n) { long[] res = new long[n]; long cur = 0; for (int k = 0; k < n; k++) { cur += d[k]; res[k] = cur; } DBG.log("Arr.fromDiffArray Result", res); return res; }
        // Purpose: Coordinate-compress an array, mapping each value to its rank | Input: int[] array | Output: int[] ranks
        public static int[] coordinateCompress(int[] a) { int[] sorted = a.clone(); Arrays.sort(sorted); int m = 0; for (int k = 0; k < sorted.length; k++) if (k == 0 || sorted[k] != sorted[k - 1]) sorted[m++] = sorted[k]; int[] ranks = new int[a.length]; for (int k = 0; k < a.length; k++) ranks[k] = lb(Arrays.copyOf(sorted, m), a[k]); DBG.log("Arr.coordinateCompress Result", ranks); return ranks; }
        // Purpose: Compute a frequency map of array elements | Input: int[] array | Output: Map<Integer,Integer>
        public static Map<Integer, Integer> frequencyMap(int[] a) { Map<Integer, Integer> res = new TreeMap<>(); for (int v : a) res.merge(v, 1, Integer::sum); DBG.log("Arr.frequencyMap Result", res); return res; }
        // Purpose: Extract unique elements of an array preserving sorted order | Input: int[] array | Output: int[]
        public static int[] uniqueElements(int[] a) { int[] sorted = a.clone(); Arrays.sort(sorted); int m = 0; for (int k = 0; k < sorted.length; k++) if (k == 0 || sorted[k] != sorted[k - 1]) sorted[m++] = sorted[k]; int[] res = Arrays.copyOf(sorted, m); DBG.log("Arr.uniqueElements Result", res); return res; }
    }

    // ============================================================
    // Bit Manipulation Utilities (Class: Bit)
    // Purpose: Common bitwise tricks and helpers for competitive programming
    // Time Complexity: O(1) for most operations, O(log N) for bit-count style loops
    // Typical Use Cases: Bitmask DP, subset enumeration, XOR problems, fast parity checks
    // ============================================================
    static class Bit {
        // Purpose: Set the bit at given position | Input: long num, int pos | Output: long
        public static long setBit(long n, int pos) { long res = n | (1L << pos); DBG.log("Bit.setBit (" + n + "," + pos + ")", res); return res; }
        // Purpose: Clear the bit at given position | Input: long num, int pos | Output: long
        public static long clearBit(long n, int pos) { long res = n & ~(1L << pos); DBG.log("Bit.clearBit (" + n + "," + pos + ")", res); return res; }
        // Purpose: Toggle (flip) the bit at given position | Input: long num, int pos | Output: long
        public static long toggleBit(long n, int pos) { long res = n ^ (1L << pos); DBG.log("Bit.toggleBit (" + n + "," + pos + ")", res); return res; }
        // Purpose: Get the bit value at given position | Input: long num, int pos | Output: int
        public static int getBit(long n, int pos) { int res = (int) ((n >> pos) & 1L); DBG.log("Bit.getBit (" + n + "," + pos + ")", res); return res; }
        // Purpose: Set bit at position to a specific 0/1 value | Input: long num, int pos, int value | Output: long
        public static long updateBit(long n, int pos, int val) { long res = (n & ~(1L << pos)) | ((long) val << pos); DBG.log("Bit.updateBit (" + n + "," + pos + "," + val + ")", res); return res; }
        // Purpose: Check if a number is a power of two | Input: long num | Output: boolean
        public static boolean isPowerOfTwo(long n) { boolean res = n > 0 && (n & (n - 1)) == 0; DBG.log("Bit.isPowerOfTwo (" + n + ")", res); return res; }
        // Purpose: Check if a number is a power of four | Input: long num | Output: boolean
        public static boolean isPowerOfFour(long n) { boolean res = isPowerOfTwo(n) && (n & 0x5555555555555555L) != 0; DBG.log("Bit.isPowerOfFour (" + n + ")", res); return res; }
        // Purpose: Count number of set bits (popcount) | Input: long num | Output: int
        public static int countSetBits(long n) { int res = Long.bitCount(n); DBG.log("Bit.countSetBits (" + n + ")", res); return res; }
        // Purpose: Get value of lowest set bit (isolated) | Input: long num | Output: long
        public static long lowestSetBit(long n) { long res = n & (-n); DBG.log("Bit.lowestSetBit (" + n + ")", res); return res; }
        // Purpose: Get value of highest set bit (isolated) | Input: long num | Output: long
        public static long highestSetBit(long n) { long res = n == 0 ? 0 : Long.highestOneBit(n); DBG.log("Bit.highestSetBit (" + n + ")", res); return res; }
        // Purpose: Remove the lowest set bit | Input: long num | Output: long
        public static long removeLowestSetBit(long n) { long res = n & (n - 1); DBG.log("Bit.removeLowestSetBit (" + n + ")", res); return res; }
        // Purpose: Compute parity (1 if odd number of set bits, else 0) | Input: long num | Output: int
        public static int parity(long n) { int res = Long.bitCount(n) & 1; DBG.log("Bit.parity (" + n + ")", res); return res; }
        // Purpose: Check if number is odd using bitwise AND | Input: long num | Output: boolean
        public static boolean isOdd(long n) { boolean res = (n & 1L) == 1L; DBG.log("Bit.isOdd (" + n + ")", res); return res; }
        // Purpose: Check if number is even using bitwise AND | Input: long num | Output: boolean
        public static boolean isEven(long n) { boolean res = (n & 1L) == 0L; DBG.log("Bit.isEven (" + n + ")", res); return res; }
        // Purpose: Swap odd and even positioned bits | Input: long num | Output: long
        public static long swapOddEvenBits(long n) { long even = (n & 0x5555555555555555L) << 1; long odd = (n & 0xAAAAAAAAAAAAAAAAL) >>> 1; long res = even | odd; DBG.log("Bit.swapOddEvenBits (" + n + ")", res); return res; }
        // Purpose: Reverse bits of a 32-bit integer | Input: int num | Output: int
        public static int reverseBits(int n) { int res = Integer.reverse(n); DBG.log("Bit.reverseBits (" + n + ")", res); return res; }
        // Purpose: Compute XOR of all numbers from 1 to N | Input: long n | Output: long
        public static long xorTillN(long n) { long res; switch ((int) (n % 4)) { case 0: res = n; break; case 1: res = 1; break; case 2: res = n + 1; break; default: res = 0; } DBG.log("Bit.xorTillN (" + n + ")", res); return res; }
        // Purpose: Find the next power of two >= n | Input: long num | Output: long
        public static long nextPowerOfTwo(long n) { if (n <= 1) { DBG.log("Bit.nextPowerOfTwo (" + n + ")", 1L); return 1L; } long res = Long.highestOneBit(n - 1) << 1; DBG.log("Bit.nextPowerOfTwo (" + n + ")", res); return res; }
        // Purpose: Convert decimal number to binary string | Input: long num | Output: String
        public static String toBinary(long n) { String res = Long.toBinaryString(n); DBG.log("Bit.toBinary (" + n + ")", res); return res; }
        // Purpose: Convert binary string to decimal value | Input: String binaryStr | Output: long
        public static long binaryToDecimal(String s) { long res = Long.parseLong(s, 2); DBG.log("Bit.binaryToDecimal (" + s + ")", res); return res; }
        // Purpose: Rotate bits of a 32-bit integer left by d positions | Input: int num, int shift | Output: int
        public static int rotateLeft(int n, int d) { int res = Integer.rotateLeft(n, d); DBG.log("Bit.rotateLeft (" + n + "," + d + ")", res); return res; }
        // Purpose: Rotate bits of a 32-bit integer right by d positions | Input: int num, int shift | Output: int
        public static int rotateRight(int n, int d) { int res = Integer.rotateRight(n, d); DBG.log("Bit.rotateRight (" + n + "," + d + ")", res); return res; }
    }

    // ============================================================
    // String Utilities (Class: Str)
    // Purpose: Common string algorithms for pattern matching and manipulation
    // Time Complexity: O(N) to O(N+M) depending on operation (see individual methods)
    // Typical Use Cases: Pattern searching, palindrome checks, hashing, anagram checks
    // ============================================================
    static class Str {
        private static final long BASE = 131, HMOD = 1_000_000_007L;

        // Purpose: Reverse a string | Input: String s | Output: String
        public static String reverse(String s) { String res = new StringBuilder(s).reverse().toString(); DBG.log("Str.reverse (" + s + ")", res); return res; }
        // Purpose: Check whether a string is a palindrome | Input: String s | Output: boolean
        public static boolean palindrome(String s) { boolean res = s.equals(reverse(s)); DBG.log("Str.palindrome (" + s + ")", res); return res; }
        // Purpose: Compute character frequency map | Input: String s | Output: int[26] (lowercase a-z counts)
        public static int[] frequency(String s) { int[] f = new int[26]; for (char c : s.toCharArray()) f[c - 'a']++; DBG.log("Str.frequency (" + s + ")", f); return f; }
        // Purpose: Sort characters of a string | Input: String s | Output: String
        public static String sortCharacters(String s) { char[] c = s.toCharArray(); Arrays.sort(c); String res = new String(c); DBG.log("Str.sortCharacters (" + s + ")", res); return res; }
        // Purpose: Run-length encode (compress) a string | Input: String s | Output: String
        public static String compress(String s) { if (s.isEmpty()) return s; StringBuilder sb = new StringBuilder(); int cnt = 1; for (int k = 1; k <= s.length(); k++) { if (k < s.length() && s.charAt(k) == s.charAt(k - 1)) cnt++; else { sb.append(s.charAt(k - 1)).append(cnt); cnt = 1; } } String res = sb.toString(); DBG.log("Str.compress (" + s + ")", res); return res; }
        // Purpose: Check if two strings are anagrams | Input: String s1, String s2 | Output: boolean
        public static boolean anagram(String s1, String s2) { boolean res = sortCharacters(s1).equals(sortCharacters(s2)); DBG.log("Str.anagram (" + s1 + "," + s2 + ")", res); return res; }
        // Purpose: Compute Longest Prefix Suffix (failure function) array used by KMP | Input: String pattern | Output: int[]
        public static int[] computeLPS(String pat) { int n = pat.length(); int[] lps = new int[n]; int len = 0, k = 1; while (k < n) { if (pat.charAt(k) == pat.charAt(len)) { lps[k++] = ++len; } else if (len != 0) { len = lps[len - 1]; } else { lps[k++] = 0; } } DBG.log("Str.computeLPS (" + pat + ")", lps); return lps; }
        // Purpose: Knuth-Morris-Pratt pattern search, returns all starting match indices | Input: String text, String pattern | Output: List<Integer>
        public static List<Integer> KMP(String text, String pat) { List<Integer> res = new ArrayList<>(); if (pat.isEmpty()) return res; int[] lps = computeLPS(pat); int k = 0, j = 0; while (k < text.length()) { if (text.charAt(k) == pat.charAt(j)) { k++; j++; if (j == pat.length()) { res.add(k - j); j = lps[j - 1]; } } else if (j != 0) { j = lps[j - 1]; } else { k++; } } DBG.log("Str.KMP matches in (" + text + "," + pat + ")", res); return res; }
        // Purpose: Compute Z-array (length of longest common prefix of s and suffix starting at i) | Input: String s | Output: int[]
        public static int[] ZAlgorithm(String s) { int n = s.length(); int[] z = new int[n]; int l = 0, r = 0; for (int k = 1; k < n; k++) { if (k < r) z[k] = Math.min(r - k, z[k - l]); while (k + z[k] < n && s.charAt(z[k]) == s.charAt(k + z[k])) z[k]++; if (k + z[k] > r) { l = k; r = k + z[k]; } } DBG.log("Str.ZAlgorithm (" + s + ")", z); return z; }
        // Purpose: Build rolling hash prefix array for O(1) substring hash queries | Input: String s | Output: long[] prefixHashes
        public static long[] rollingHash(String s) { int n = s.length(); long[] h = new long[n + 1]; for (int k = 0; k < n; k++) h[k + 1] = (h[k] * BASE + s.charAt(k)) % HMOD; DBG.log("Str.rollingHash (" + s + ")", h); return h; }
        // Purpose: Query hash of substring [l, r] (0-indexed, inclusive) using precomputed hash & power arrays | Input: long[] prefixHashes, long[] powers, int l, int r | Output: long
        public static long substrHash(long[] h, long[] pw, int l, int r) { long res = ((h[r + 1] - h[l] * pw[r - l + 1]) % HMOD + HMOD) % HMOD; DBG.log("Str.substrHash [" + l + "," + r + "]", res); return res; }
        // Purpose: Precompute BASE powers up to length n for rolling hash use | Input: int length | Output: long[]
        public static long[] powers(int n) { long[] pw = new long[n + 1]; pw[0] = 1; for (int k = 1; k <= n; k++) pw[k] = (pw[k - 1] * BASE) % HMOD; return pw; }
        // Purpose: Rabin-Karp pattern search using rolling hash, returns all starting match indices | Input: String text, String pattern | Output: List<Integer>
        public static List<Integer> RabinKarp(String text, String pat) { List<Integer> res = new ArrayList<>(); int n = text.length(), m = pat.length(); if (m == 0 || m > n) return res; long[] hT = rollingHash(text), pw = powers(n); long pHash = 0; for (int k = 0; k < m; k++) pHash = (pHash * BASE + pat.charAt(k)) % HMOD; for (int k = 0; k + m <= n; k++) { long cur = substrHash(hT, pw, k, k + m - 1); if (cur == pHash && text.regionMatches(k, pat, 0, m)) res.add(k); } DBG.log("Str.RabinKarp matches in (" + text + "," + pat + ")", res); return res; }
        // Purpose: Longest Prefix which is also a Suffix of the whole string (from LPS array) | Input: String s | Output: int
        public static int longestPrefixSuffix(String s) { int[] lps = computeLPS(s); int res = lps.length == 0 ? 0 : lps[lps.length - 1]; DBG.log("Str.longestPrefixSuffix (" + s + ")", res); return res; }
    }

    // ============================================================
    // Graph Algorithms (Class: Graph)
    // Purpose: Standard graph traversal, shortest path, MST and ordering algorithms
    // Time Complexity: BFS/DFS O(V+E), Dijkstra O(E log V), Bellman-Ford O(V*E),
    //                   Floyd-Warshall O(V^3), Kruskal/Prim O(E log V)
    // Typical Use Cases: Shortest paths, connectivity, cycle detection, MST construction
    // ============================================================
    static class Graph {
        // Purpose: Build adjacency list from edge list | Input: int nodeCount, int[][] edges, boolean directed | Output: List<int[]>[]
        public static List<int[]>[] build(int n, int[][] edges, boolean directed) { List<int[]>[] adj = new List[n]; for (int k = 0; k < n; k++) adj[k] = new ArrayList<>(); for (int[] e : edges) { int u = e[0], v = e[1], w = e.length > 2 ? e[2] : 1; adj[u].add(new int[]{v, w}); if (!directed) adj[v].add(new int[]{u, w}); } DBG.msg("Graph.build N=" + n + " directed=" + directed); return adj; }
        // Purpose: Breadth-First Search returning distance array from source | Input: int source, List<int[]>[] adjacencyList | Output: int[] dist
        public static int[] BFS(int src, List<int[]>[] adj) { int n = adj.length; int[] dist = new int[n]; Arrays.fill(dist, -1); Queue<Integer> q = new ArrayDeque<>(); dist[src] = 0; q.add(src); while (!q.isEmpty()) { int u = q.poll(); for (int[] e : adj[u]) if (dist[e[0]] == -1) { dist[e[0]] = dist[u] + 1; q.add(e[0]); } } DBG.log("Graph.BFS from " + src, dist); return dist; }
        // Purpose: Depth-First Search returning visited order | Input: int source, List<int[]>[] adjacencyList | Output: List<Integer> order
        public static List<Integer> DFS(int src, List<int[]>[] adj) { List<Integer> order = new ArrayList<>(); boolean[] vis = new boolean[adj.length]; Deque<Integer> stack = new ArrayDeque<>(); stack.push(src); while (!stack.isEmpty()) { int u = stack.pop(); if (vis[u]) continue; vis[u] = true; order.add(u); for (int[] e : adj[u]) if (!vis[e[0]]) stack.push(e[0]); } DBG.log("Graph.DFS from " + src, order); return order; }
        // Purpose: Dijkstra's shortest path (non-negative weights) | Input: int source, List<int[]>[] adjacencyList | Output: long[] dist
        public static long[] Dijkstra(int src, List<int[]>[] adj) { int n = adj.length; long[] dist = new long[n]; Arrays.fill(dist, Long.MAX_VALUE / 2); dist[src] = 0; PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1])); pq.add(new long[]{src, 0}); while (!pq.isEmpty()) { long[] cur = pq.poll(); int u = (int) cur[0]; long d = cur[1]; if (d > dist[u]) continue; for (int[] e : adj[u]) { long nd = d + e[1]; if (nd < dist[e[0]]) { dist[e[0]] = nd; pq.add(new long[]{e[0], nd}); } } } DBG.log("Graph.Dijkstra from " + src, dist); return dist; }
        // Purpose: Bellman-Ford shortest path, detects negative cycles | Input: int source, int nodeCount, int[][] edges(u,v,w) | Output: long[] dist (null if negative cycle)
        public static long[] BellmanFord(int src, int n, int[][] edges) { long[] dist = new long[n]; Arrays.fill(dist, Long.MAX_VALUE / 2); dist[src] = 0; for (int it = 0; it < n - 1; it++) for (int[] e : edges) if (dist[e[0]] < Long.MAX_VALUE / 2 && dist[e[0]] + e[2] < dist[e[1]]) dist[e[1]] = dist[e[0]] + e[2]; for (int[] e : edges) if (dist[e[0]] < Long.MAX_VALUE / 2 && dist[e[0]] + e[2] < dist[e[1]]) { DBG.msg("Graph.BellmanFord Negative Cycle Detected"); return null; } DBG.log("Graph.BellmanFord from " + src, dist); return dist; }
        // Purpose: Floyd-Warshall all-pairs shortest path | Input: long[][] adjacencyMatrix (INF for no edge) | Output: long[][] dist
        public static long[][] FloydWarshall(long[][] mat) { int n = mat.length; long[][] dist = new long[n][n]; for (int k = 0; k < n; k++) dist[k] = mat[k].clone(); for (int k = 0; k < n; k++) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (dist[i][k] + dist[k][j] < dist[i][j]) dist[i][j] = dist[i][k] + dist[k][j]; DBG.msg("Graph.FloydWarshall Completed N=" + n); return dist; }
        // Purpose: Topological sort using Kahn's algorithm (BFS based) | Input: int nodeCount, List<int[]>[] adjacencyList | Output: List<Integer> order (empty if cycle)
        public static List<Integer> topoKahn(int n, List<int[]>[] adj) { int[] indeg = new int[n]; for (int u = 0; u < n; u++) for (int[] e : adj[u]) indeg[e[0]]++; Queue<Integer> q = new ArrayDeque<>(); for (int k = 0; k < n; k++) if (indeg[k] == 0) q.add(k); List<Integer> order = new ArrayList<>(); while (!q.isEmpty()) { int u = q.poll(); order.add(u); for (int[] e : adj[u]) if (--indeg[e[0]] == 0) q.add(e[0]); } if (order.size() != n) { DBG.msg("Graph.topoKahn Cycle Detected"); return new ArrayList<>(); } DBG.log("Graph.topoKahn Order", order); return order; }
        // Purpose: Topological sort using DFS-based approach | Input: int nodeCount, List<int[]>[] adjacencyList | Output: List<Integer> order
        public static List<Integer> topoDFS(int n, List<int[]>[] adj) { boolean[] vis = new boolean[n]; Deque<Integer> stack = new ArrayDeque<>(); for (int k = 0; k < n; k++) if (!vis[k]) topoDFSUtil(k, adj, vis, stack); List<Integer> order = new ArrayList<>(stack); DBG.log("Graph.topoDFS Order", order); return order; }
        private static void topoDFSUtil(int u, List<int[]>[] adj, boolean[] vis, Deque<Integer> stack) { vis[u] = true; for (int[] e : adj[u]) if (!vis[e[0]]) topoDFSUtil(e[0], adj, vis, stack); stack.push(u); }
        // Purpose: Detect cycle in an undirected graph | Input: int nodeCount, List<int[]>[] adjacencyList | Output: boolean
        public static boolean cycleUndirected(int n, List<int[]>[] adj) { boolean[] vis = new boolean[n]; for (int k = 0; k < n; k++) if (!vis[k] && cycleUndirectedUtil(k, -1, adj, vis)) { DBG.msg("Graph.cycleUndirected Found"); return true; } DBG.msg("Graph.cycleUndirected Not Found"); return false; }
        private static boolean cycleUndirectedUtil(int u, int parent, List<int[]>[] adj, boolean[] vis) { vis[u] = true; for (int[] e : adj[u]) { if (!vis[e[0]]) { if (cycleUndirectedUtil(e[0], u, adj, vis)) return true; } else if (e[0] != parent) return true; } return false; }
        // Purpose: Detect cycle in a directed graph | Input: int nodeCount, List<int[]>[] adjacencyList | Output: boolean
        public static boolean cycleDirected(int n, List<int[]>[] adj) { int[] state = new int[n]; for (int k = 0; k < n; k++) if (state[k] == 0 && cycleDirectedUtil(k, adj, state)) { DBG.msg("Graph.cycleDirected Found"); return true; } DBG.msg("Graph.cycleDirected Not Found"); return false; }
        private static boolean cycleDirectedUtil(int u, List<int[]>[] adj, int[] state) { state[u] = 1; for (int[] e : adj[u]) { if (state[e[0]] == 1) return true; if (state[e[0]] == 0 && cycleDirectedUtil(e[0], adj, state)) return true; } state[u] = 2; return false; }
        // Purpose: Check whether a graph is bipartite (2-colorable) | Input: int nodeCount, List<int[]>[] adjacencyList | Output: boolean
        public static boolean isBipartite(int n, List<int[]>[] adj) { int[] color = new int[n]; Arrays.fill(color, -1); for (int s = 0; s < n; s++) { if (color[s] != -1) continue; color[s] = 0; Queue<Integer> q = new ArrayDeque<>(); q.add(s); while (!q.isEmpty()) { int u = q.poll(); for (int[] e : adj[u]) { if (color[e[0]] == -1) { color[e[0]] = 1 - color[u]; q.add(e[0]); } else if (color[e[0]] == color[u]) { DBG.msg("Graph.isBipartite False"); return false; } } } } DBG.msg("Graph.isBipartite True"); return true; }
        // Purpose: Kruskal's Minimum Spanning Tree using DSU | Input: int nodeCount, int[][] edges(u,v,w) | Output: long totalWeight
        public static long KruskalMST(int n, int[][] edges) { int[][] sorted = edges.clone(); Arrays.sort(sorted, (a, b) -> Integer.compare(a[2], b[2])); DSU dsu = new DSU(n); long total = 0; for (int[] e : sorted) if (dsu.union(e[0], e[1])) total += e[2]; DBG.log("Graph.KruskalMST Total Weight", total); return total; }
        // Purpose: Prim's Minimum Spanning Tree | Input: int nodeCount, List<int[]>[] adjacencyList | Output: long totalWeight
        public static long PrimMST(int n, List<int[]>[] adj) { boolean[] vis = new boolean[n]; PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1])); pq.add(new int[]{0, 0}); long total = 0; int count = 0; while (!pq.isEmpty() && count < n) { int[] cur = pq.poll(); if (vis[cur[0]]) continue; vis[cur[0]] = true; total += cur[1]; count++; for (int[] e : adj[cur[0]]) if (!vis[e[0]]) pq.add(new int[]{e[0], e[1]}); } DBG.log("Graph.PrimMST Total Weight", total); return total; }
    }

    // ============================================================
    // Tree Algorithms (Class: Tree)
    // Purpose: Rooted tree preprocessing for ancestor and range queries
    // Time Complexity: Build O(N log N), LCA query O(log N)
    // Typical Use Cases: LCA queries, kth ancestor queries, subtree range queries via Euler Tour
    // ============================================================
    static class Tree {
        int n, LOG; int[][] up; int[] depth, tin, tout; List<Integer>[] adj; int timer = 0;

        // Purpose: Initialize tree structure for Binary Lifting / LCA / Euler Tour | Input: int nodeCount, List<Integer>[] adjacencyList, int root | Output: Tree instance
        public Tree(int n, List<Integer>[] adj, int root) { this.n = n; this.adj = adj; this.LOG = Math.max(1, (int) (Math.log(n) / Math.log(2)) + 1); this.up = new int[LOG][n]; this.depth = new int[n]; this.tin = new int[n]; this.tout = new int[n]; dfsBuild(root, root); DBG.msg("Tree.Init Built with root " + root); }
        private void dfsBuild(int u, int parent) { tin[u] = timer++; up[0][u] = parent; for (int k = 1; k < LOG; k++) up[k][u] = up[k - 1][up[k - 1][u]]; for (int v : adj[u]) if (v != parent) { depth[v] = depth[u] + 1; dfsBuild(v, u); } tout[u] = timer++; }
        // Purpose: Find the kth ancestor of a node using Binary Lifting | Input: int node, int k | Output: int ancestor (-1 if none)
        public int kthAncestor(int node, int k) { for (int i = 0; i < LOG; i++) if (((k >> i) & 1) == 1) { node = up[i][node]; if (node == -1) return -1; } DBG.log("Tree.kthAncestor (" + node + "," + k + ")", node); return node; }
        // Purpose: Find Lowest Common Ancestor of two nodes using Binary Lifting | Input: int nodeA, int nodeB | Output: int lca
        public int LCA(int a, int b) { if (depth[a] < depth[b]) { int t = a; a = b; b = t; } int diff = depth[a] - depth[b]; a = kthAncestor(a, diff); if (a == b) { DBG.log("Tree.LCA", a); return a; } for (int k = LOG - 1; k >= 0; k--) if (up[k][a] != up[k][b]) { a = up[k][a]; b = up[k][b]; } int res = up[0][a]; DBG.log("Tree.LCA", res); return res; }
        // Purpose: Check whether node u is an ancestor of node v using Euler Tour timestamps | Input: int u, int v | Output: boolean
        public boolean isAncestor(int u, int v) { boolean res = tin[u] <= tin[v] && tout[v] <= tout[u]; DBG.log("Tree.isAncestor (" + u + "," + v + ")", res); return res; }
    }

    // ============================================================
    // Fenwick Tree / Binary Indexed Tree (Class: Fenwick)
    // Purpose: Efficient prefix sum queries with point/range updates
    // Time Complexity: build O(N log N), update O(log N), query O(log N)
    // Typical Use Cases: Prefix sums, inversion counting, range update range query with two BITs
    // ============================================================
    static class Fenwick {
        private final int n; private final long[] tree;

        // Purpose: Initialize an empty Fenwick Tree of given size | Input: int size | Output: Fenwick instance
        public Fenwick(int n) { this.n = n; this.tree = new long[n + 1]; DBG.msg("Fenwick.Init size=" + n); }
        // Purpose: Build Fenwick Tree from an initial array in O(N log N) | Input: long[] array | Output: void
        public void build(long[] a) { for (int k = 0; k < a.length; k++) update(k + 1, a[k]); DBG.msg("Fenwick.build Completed"); }
        // Purpose: Add value to index (1-indexed) | Input: int index, long delta | Output: void
        public void update(int idx, long delta) { for (; idx <= n; idx += idx & (-idx)) tree[idx] += delta; DBG.log("Fenwick.update Idx " + idx, delta); }
        // Purpose: Compute prefix sum [1, idx] | Input: int index | Output: long
        public long prefixQuery(int idx) { long res = 0; for (; idx > 0; idx -= idx & (-idx)) res += tree[idx]; DBG.log("Fenwick.prefixQuery [1," + idx + "]", res); return res; }
        // Purpose: Compute range sum [l, r] (1-indexed, inclusive) | Input: int left, int right | Output: long
        public long rangeQuery(int l, int r) { long res = prefixQuery(r) - prefixQuery(l - 1); DBG.log("Fenwick.rangeQuery [" + l + "," + r + "]", res); return res; }
    }

    // ============================================================
    // Segment Tree with Range Min/Max and Lazy Propagation (Class: STAdv)
    // Purpose: Advanced segment tree supporting range sum/min/max with range updates
    // Time Complexity: build O(N), update O(log N), query O(log N)
    // Typical Use Cases: Range sum/min/max queries with range add updates (e.g. range increment problems)
    // Note: The original ST class (point update, range sum query) is preserved above untouched.
    // ============================================================
    static class STAdv {
        private final int n; private final long[] sumT, minT, maxT, lazy; private final long[] base;

        // Purpose: Build advanced segment tree supporting sum/min/max with lazy propagation | Input: long[] array | Output: STAdv instance
        public STAdv(long[] a) { this.n = a.length; this.base = a; this.sumT = new long[4 * n]; this.minT = new long[4 * n]; this.maxT = new long[4 * n]; this.lazy = new long[4 * n]; if (n > 0) build(1, 0, n - 1); DBG.log("STAdv.Init Input", a); }
        private void build(int node, int s, int e) { if (s == e) { sumT[node] = base[s]; minT[node] = base[s]; maxT[node] = base[s]; return; } int m = (s + e) / 2; build(2 * node, s, m); build(2 * node + 1, m + 1, e); pull(node); }
        private void pull(int node) { sumT[node] = sumT[2 * node] + sumT[2 * node + 1]; minT[node] = Math.min(minT[2 * node], minT[2 * node + 1]); maxT[node] = Math.max(maxT[2 * node], maxT[2 * node + 1]); }
        private void push(int node, int s, int e) { if (lazy[node] == 0) return; int m = (s + e) / 2; applyLazy(2 * node, s, m, lazy[node]); applyLazy(2 * node + 1, m + 1, e, lazy[node]); lazy[node] = 0; }
        private void applyLazy(int node, int s, int e, long val) { sumT[node] += val * (e - s + 1); minT[node] += val; maxT[node] += val; lazy[node] += val; }
        // Purpose: Add value to every element in range [l, r] (lazy propagation) | Input: int left, int right, long delta | Output: void
        public void rangeUpdate(int l, int r, long val) { rangeUpdate(1, 0, n - 1, l, r, val); DBG.log("STAdv.rangeUpdate [" + l + "," + r + "]", val); }
        private void rangeUpdate(int node, int s, int e, int l, int r, long val) { if (r < s || e < l) return; if (l <= s && e <= r) { applyLazy(node, s, e, val); return; } push(node, s, e); int m = (s + e) / 2; rangeUpdate(2 * node, s, m, l, r, val); rangeUpdate(2 * node + 1, m + 1, e, l, r, val); pull(node); }
        // Purpose: Query range sum over [l, r] | Input: int left, int right | Output: long
        public long rangeSum(int l, int r) { long res = query(1, 0, n - 1, l, r, 0); DBG.log("STAdv.rangeSum [" + l + "," + r + "]", res); return res; }
        // Purpose: Query range minimum over [l, r] | Input: int left, int right | Output: long
        public long rangeMin(int l, int r) { long res = query(1, 0, n - 1, l, r, 1); DBG.log("STAdv.rangeMin [" + l + "," + r + "]", res); return res; }
        // Purpose: Query range maximum over [l, r] | Input: int left, int right | Output: long
        public long rangeMax(int l, int r) { long res = query(1, 0, n - 1, l, r, 2); DBG.log("STAdv.rangeMax [" + l + "," + r + "]", res); return res; }
        private long query(int node, int s, int e, int l, int r, int mode) { if (r < s || e < l) return mode == 1 ? Long.MAX_VALUE : mode == 2 ? Long.MIN_VALUE : 0; if (l <= s && e <= r) return mode == 0 ? sumT[node] : mode == 1 ? minT[node] : maxT[node]; push(node, s, e); int m = (s + e) / 2; long left = query(2 * node, s, m, l, r, mode), right = query(2 * node + 1, m + 1, e, l, r, mode); return mode == 0 ? left + right : mode == 1 ? Math.min(left, right) : Math.max(left, right); }
    }

    // ============================================================
    // Trie / Prefix Tree (Class: Trie)
    // Purpose: Efficient storage and lookup of strings by prefix
    // Time Complexity: insert/search/delete O(L) where L is string length
    // Typical Use Cases: Autocomplete, prefix counting, word dictionaries, XOR tries
    // ============================================================
    static class Trie {
        private static final int ALPHA = 26;
        private final TrieNode root = new TrieNode();

        private static class TrieNode { TrieNode[] child = new TrieNode[ALPHA]; boolean end = false; int count = 0; }

        // Purpose: Insert a lowercase word into the trie | Input: String word | Output: void
        public void insert(String word) { TrieNode cur = root; for (char c : word.toCharArray()) { int idx = c - 'a'; if (cur.child[idx] == null) cur.child[idx] = new TrieNode(); cur = cur.child[idx]; cur.count++; } cur.end = true; DBG.log("Trie.insert", word); }
        // Purpose: Search whether an exact word exists in the trie | Input: String word | Output: boolean
        public boolean search(String word) { TrieNode node = traverse(word); boolean res = node != null && node.end; DBG.log("Trie.search (" + word + ")", res); return res; }
        // Purpose: Check whether any word in the trie starts with the given prefix | Input: String prefix | Output: boolean
        public boolean startsWith(String prefix) { boolean res = traverse(prefix) != null; DBG.log("Trie.startsWith (" + prefix + ")", res); return res; }
        private TrieNode traverse(String s) { TrieNode cur = root; for (char c : s.toCharArray()) { int idx = c - 'a'; if (cur.child[idx] == null) return null; cur = cur.child[idx]; } return cur; }
        // Purpose: Delete a word from the trie if present | Input: String word | Output: boolean deleted
        public boolean delete(String word) { if (!search(word)) { DBG.log("Trie.delete Not Found", word); return false; } deleteUtil(root, word, 0); DBG.log("Trie.delete", word); return true; }
        private void deleteUtil(TrieNode node, String word, int depth) { if (depth == word.length()) { node.end = false; return; } int idx = word.charAt(depth) - 'a'; TrieNode child = node.child[idx]; if (child == null) return; child.count--; if (depth == word.length() - 1) child.end = false; if (child.count <= 0) node.child[idx] = null; else deleteUtil(child, word, depth + 1); }
    }

    // ============================================================
    // Number Theory Utilities (Class: NT)
    // Purpose: Combinatorics, factorization and multiplicative-function helpers
    // Time Complexity: sieve/SPF O(N log log N), factorial precompute O(N), nCr O(1) after precompute
    // Typical Use Cases: Combinatorics (nCr/nPr), prime factorization, Euler Totient, divisor enumeration
    // ============================================================
    static class NT {
        // Purpose: Precompute factorials modulo MOD up to n | Input: int n | Output: long[] fact
        public static long[] factorial(int n) { long[] f = new long[n + 1]; f[0] = 1; for (int k = 1; k <= n; k++) f[k] = Mod.mul(f[k - 1], k); DBG.msg("NT.factorial Precomputed up to " + n); return f; }
        // Purpose: Compute n! % MOD for a single value (no precompute) | Input: long n | Output: long
        public static long factorialMod(long n) { long res = 1; for (long k = 2; k <= n; k++) res = Mod.mul(res, k); DBG.log("NT.factorialMod (" + n + ")", res); return res; }
        // Purpose: Precompute inverse factorials modulo MOD up to n | Input: long[] factorialArray | Output: long[] invFact
        public static long[] inverseFactorial(long[] fact) { int n = fact.length - 1; long[] inv = new long[n + 1]; inv[n] = Mod.inv(fact[n]); for (int k = n; k > 0; k--) inv[k - 1] = Mod.mul(inv[k], k); DBG.msg("NT.inverseFactorial Precomputed up to " + n); return inv; }
        // Purpose: Compute nCr % MOD using precomputed factorial and inverse factorial arrays | Input: long[] fact, long[] invFact, int n, int r | Output: long
        public static long nCr(long[] fact, long[] invFact, int n, int r) { if (r < 0 || r > n) return 0; long res = Mod.mul(fact[n], Mod.mul(invFact[r], invFact[n - r])); DBG.log("NT.nCr (" + n + "," + r + ")", res); return res; }
        // Purpose: Compute nPr % MOD using precomputed factorial and inverse factorial arrays | Input: long[] fact, long[] invFact, int n, int r | Output: long
        public static long nPr(long[] fact, long[] invFact, int n, int r) { if (r < 0 || r > n) return 0; long res = Mod.mul(fact[n], invFact[n - r]); DBG.log("NT.nPr (" + n + "," + r + ")", res); return res; }
        // Purpose: Compute Smallest Prime Factor table via linear sieve | Input: int n | Output: int[] spf
        public static int[] SPF(int n) { int[] spf = new int[n + 1]; for (int k = 2; k <= n; k++) { if (spf[k] == 0) for (int j = k; j <= n; j += k) if (spf[j] == 0) spf[j] = k; } DBG.msg("NT.SPF Precomputed up to " + n); return spf; }
        // Purpose: Generate prime table using Sieve of Eratosthenes (delegates to Mth.sieve) | Input: int n | Output: boolean[]
        public static boolean[] sieve(int n) { boolean[] res = Mth.sieve(n); DBG.msg("NT.sieve Delegated for N=" + n); return res; }
        // Purpose: Compute prime factorization of n using SPF table | Input: int[] spfTable, int n | Output: Map<Integer,Integer> prime->exponent
        public static Map<Integer, Integer> primeFactors(int[] spf, int n) { Map<Integer, Integer> res = new TreeMap<>(); while (n > 1) { res.merge(spf[n], 1, Integer::sum); n /= spf[n]; } DBG.log("NT.primeFactors", res); return res; }
        // Purpose: Compute prime factorization of n without a precomputed SPF table | Input: long n | Output: Map<Long,Integer> prime->exponent
        public static Map<Long, Integer> primeFactors(long n) { Map<Long, Integer> res = new TreeMap<>(); for (long p = 2; p * p <= n; p++) while (n % p == 0) { res.merge(p, 1, Integer::sum); n /= p; } if (n > 1) res.merge(n, 1, Integer::sum); DBG.log("NT.primeFactors", res); return res; }
        // Purpose: Find all divisors of n in O(sqrt(N)) | Input: long n | Output: List<Long> divisors
        public static List<Long> divisors(long n) { List<Long> res = new ArrayList<>(); for (long k = 1; k * k <= n; k++) if (n % k == 0) { res.add(k); if (k != n / k) res.add(n / k); } Collections.sort(res); DBG.log("NT.divisors (" + n + ")", res); return res; }
        // Purpose: Compute Euler's Totient function phi(n) | Input: long n | Output: long
        public static long eulerTotient(long n) { long res = n; long orig = n; for (long p = 2; p * p <= n; p++) { if (n % p == 0) { while (n % p == 0) n /= p; res -= res / p; } } if (n > 1) res -= res / n; DBG.log("NT.eulerTotient (" + orig + ")", res); return res; }
        // Purpose: Compute Mobius function values for all integers up to n | Input: int n | Output: int[] mu
        public static int[] mobius(int n) { int[] mu = new int[n + 1]; int[] spf = SPF(n); mu[1] = 1; for (int k = 2; k <= n; k++) { int x = k, lastP = -1, p = spf[k]; mu[k] = 1; while (x > 1) { int cp = spf[x]; if (cp == lastP) { mu[k] = 0; break; } mu[k] *= -1; lastP = cp; x /= cp; } } DBG.msg("NT.mobius Precomputed up to " + n); return mu; }
    }

    // ============================================================
    // Common Algorithm Templates (Class: Algo)
    // Purpose: Frequently reused algorithmic templates and patterns
    // Time Complexity: O(N) for most templates, O(N log N) for sorting-based ones
    // Typical Use Cases: Sliding window, two pointers, interval merging, subarray problems
    // ============================================================
    static class Algo {
        // Purpose: Kadane's algorithm for maximum subarray sum | Input: int[] array | Output: long maxSum
        public static long kadane(int[] a) { long best = a.length == 0 ? 0 : a[0], cur = a.length == 0 ? 0 : a[0]; for (int k = 1; k < a.length; k++) { cur = Math.max(a[k], cur + a[k]); best = Math.max(best, cur); } DBG.log("Algo.kadane", best); return best; }
        // Purpose: Sliding window template returning max sum of any window of size k | Input: int[] array, int windowSize | Output: long
        public static long slidingWindow(int[] a, int k) { long sum = 0; for (int i = 0; i < k && i < a.length; i++) sum += a[i]; long best = sum; for (int i = k; i < a.length; i++) { sum += a[i] - a[i - k]; best = Math.max(best, sum); } DBG.log("Algo.slidingWindow k=" + k, best); return best; }
        // Purpose: Two pointer template checking if a pair sums to target in sorted array | Input: int[] sortedArray, int target | Output: boolean
        public static boolean twoPointer(int[] a, int target) { int l = 0, r = a.length - 1; while (l < r) { int sum = a[l] + a[r]; if (sum == target) { DBG.log("Algo.twoPointer Found pair for " + target, new int[]{a[l], a[r]}); return true; } if (sum < target) l++; else r--; } DBG.log("Algo.twoPointer Found for " + target, false); return false; }
        // Purpose: Merge overlapping intervals | Input: int[][] intervals(start,end) | Output: List<int[]> merged
        public static List<int[]> mergeIntervals(int[][] intervals) { int[][] sorted = intervals.clone(); Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0])); List<int[]> res = new ArrayList<>(); for (int[] iv : sorted) { if (res.isEmpty() || res.get(res.size() - 1)[1] < iv[0]) res.add(iv.clone()); else res.get(res.size() - 1)[1] = Math.max(res.get(res.size() - 1)[1], iv[1]); } DBG.log("Algo.mergeIntervals Result", res); return res; }
        // Purpose: Rearrange array into the next lexicographic permutation in-place | Input: int[] array | Output: boolean hasNext
        public static boolean nextPermutation(int[] a) { int n = a.length, i = n - 2; while (i >= 0 && a[i] >= a[i + 1]) i--; if (i < 0) { Arrays.sort(a); DBG.msg("Algo.nextPermutation Wrapped to first"); return false; } int j = n - 1; while (a[j] <= a[i]) j--; int t = a[i]; a[i] = a[j]; a[j] = t; for (int l = i + 1, r = n - 1; l < r; l++, r--) { t = a[l]; a[l] = a[r]; a[r] = t; } DBG.log("Algo.nextPermutation Result", a); return true; }
        // Purpose: Dutch National Flag partitioning (sort array of 0s, 1s, 2s in-place) | Input: int[] array | Output: void
        public static void dutchFlag(int[] a) { int lo = 0, mid = 0, hi = a.length - 1; while (mid <= hi) { if (a[mid] == 0) { int t = a[lo]; a[lo] = a[mid]; a[mid] = t; lo++; mid++; } else if (a[mid] == 1) mid++; else { int t = a[mid]; a[mid] = a[hi]; a[hi] = t; hi--; } } DBG.log("Algo.dutchFlag Result", a); }
        // Purpose: Compute sliding window maximums using a monotonic deque | Input: int[] array, int windowSize | Output: int[] maxes
        public static int[] monotonicQueueMax(int[] a, int k) { int n = a.length; int[] res = new int[n - k + 1]; Deque<Integer> dq = new ArrayDeque<>(); for (int i = 0; i < n; i++) { while (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst(); while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) dq.pollLast(); dq.addLast(i); if (i >= k - 1) res[i - k + 1] = a[dq.peekFirst()]; } DBG.log("Algo.monotonicQueueMax k=" + k, res); return res; }
        // Purpose: Compute prefix sum array (0-indexed, prefix[i] = sum of a[0..i-1]) | Input: int[] array | Output: long[]
        public static long[] prefixSum(int[] a) { long[] res = Arr.pSum(a); DBG.msg("Algo.prefixSum Delegated to Arr.pSum"); return res; }
        // Purpose: Compute prefix XOR array (0-indexed, prefix[i] = XOR of a[0..i-1]) | Input: int[] array | Output: long[]
        public static long[] prefixXor(int[] a) { int n = a.length; long[] p = new long[n + 1]; for (int k = 0; k < n; k++) p[k + 1] = p[k] ^ a[k]; DBG.log("Algo.prefixXor Result", p); return p; }
        // Purpose: Build a difference array from a given array for O(1) range updates | Input: int[] array | Output: long[] diff
        public static long[] differenceArray(int[] a) { int n = a.length; long[] d = new long[n + 1]; d[0] = a[0]; for (int k = 1; k < n; k++) d[k] = a[k] - a[k - 1]; DBG.log("Algo.differenceArray Result", d); return d; }
    }

    // ============================================================
    // Matrix Utilities (Class: Matrix)
    // Purpose: Common 2D matrix transformations
    // Time Complexity: O(R*C) for all operations
    // Typical Use Cases: Image/grid rotation problems, matrix preprocessing
    // ============================================================
    static class Matrix {
        // Purpose: Compute transpose of a matrix | Input: int[][] matrix | Output: int[][]
        public static int[][] transpose(int[][] m) { int r = m.length, c = m[0].length; int[][] res = new int[c][r]; for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) res[j][i] = m[i][j]; DBG.msg("Matrix.transpose Completed " + r + "x" + c); return res; }
        // Purpose: Rotate matrix 90 degrees clockwise | Input: int[][] matrix | Output: int[][]
        public static int[][] rotate90(int[][] m) { int[][] t = transpose(m); int[][] res = reverseRows(t); DBG.msg("Matrix.rotate90 Completed"); return res; }
        // Purpose: Rotate matrix 180 degrees | Input: int[][] matrix | Output: int[][]
        public static int[][] rotate180(int[][] m) { int[][] res = rotate90(rotate90(m)); DBG.msg("Matrix.rotate180 Completed"); return res; }
        // Purpose: Rotate matrix 270 degrees clockwise (90 counter-clockwise) | Input: int[][] matrix | Output: int[][]
        public static int[][] rotate270(int[][] m) { int[][] res = rotate90(rotate90(rotate90(m))); DBG.msg("Matrix.rotate270 Completed"); return res; }
        // Purpose: Reverse the order of rows in a matrix | Input: int[][] matrix | Output: int[][]
        public static int[][] reverseRows(int[][] m) { int r = m.length; int[][] res = new int[r][]; for (int i = 0; i < r; i++) res[i] = m[r - 1 - i].clone(); DBG.msg("Matrix.reverseRows Completed"); return res; }
        // Purpose: Reverse the order of columns in a matrix | Input: int[][] matrix | Output: int[][]
        public static int[][] reverseColumns(int[][] m) { int r = m.length, c = m[0].length; int[][] res = new int[r][c]; for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) res[i][j] = m[i][c - 1 - j]; DBG.msg("Matrix.reverseColumns Completed"); return res; }
        // Purpose: Create a deep copy of a matrix | Input: int[][] matrix | Output: int[][]
        public static int[][] copy(int[][] m) { int[][] res = new int[m.length][]; for (int i = 0; i < m.length; i++) res[i] = m[i].clone(); DBG.msg("Matrix.copy Completed"); return res; }
    }

    // ============================================================
    // Geometry Utilities (Class: Geo)
    // Purpose: Basic 2D computational geometry primitives
    // Time Complexity: O(1) per operation
    // Typical Use Cases: Convex hull orientation checks, distance calculations, line intersection
    // ============================================================
    static class Geo {
        // Purpose: Compute Euclidean distance between two points | Input: double x1, double y1, double x2, double y2 | Output: double
        public static double distance(double x1, double y1, double x2, double y2) { double res = Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1)); DBG.log("Geo.distance ((" + x1 + "," + y1 + "),(" + x2 + "," + y2 + "))", res); return res; }
        // Purpose: Determine orientation of ordered triplet (p, q, r): 0=collinear, 1=clockwise, 2=counterclockwise | Input: double[] p, double[] q, double[] r | Output: int
        public static int orientation(double[] p, double[] q, double[] r) { double val = (q[1] - p[1]) * (r[0] - q[0]) - (q[0] - p[0]) * (r[1] - q[1]); int res = Math.abs(val) < 1e-9 ? 0 : (val > 0 ? 1 : 2); DBG.log("Geo.orientation", res); return res; }
        // Purpose: Compute 2D cross product of vectors OA and OB | Input: double[] O, double[] A, double[] B | Output: double
        public static double cross(double[] o, double[] a, double[] b) { double res = (a[0] - o[0]) * (b[1] - o[1]) - (a[1] - o[1]) * (b[0] - o[0]); DBG.log("Geo.cross", res); return res; }
        // Purpose: Compute 2D dot product of vectors OA and OB | Input: double[] O, double[] A, double[] B | Output: double
        public static double dot(double[] o, double[] a, double[] b) { double res = (a[0] - o[0]) * (b[0] - o[0]) + (a[1] - o[1]) * (b[1] - o[1]); DBG.log("Geo.dot", res); return res; }
    }

    // ============================================================
    // Common Data Structures (Class: DS)
    // Purpose: Lightweight generic container holders for tuples, edges and graph search states
    // Time Complexity: O(1) construction and comparison
    // Typical Use Cases: Sorting by a field, priority queue states, storing weighted edges
    // ============================================================
    static class DS {
        // Purpose: Generic ordered pair, comparable by first then second element | Input: A first, B second | Output: Pair instance
        static class Pair<A extends Comparable<A>, B extends Comparable<B>> implements Comparable<Pair<A, B>> {
            A first; B second;
            public Pair(A a, B b) { this.first = a; this.second = b; }
            public int compareTo(Pair<A, B> o) { int c = first.compareTo(o.first); return c != 0 ? c : second.compareTo(o.second); }
            public String toString() { return "(" + first + "," + second + ")"; }
        }
        // Purpose: Generic ordered triplet, comparable field-by-field | Input: A first, B second, C third | Output: Triplet instance
        static class Triplet<A extends Comparable<A>, B extends Comparable<B>, C extends Comparable<C>> implements Comparable<Triplet<A, B, C>> {
            A first; B second; C third;
            public Triplet(A a, B b, C c) { this.first = a; this.second = b; this.third = c; }
            public int compareTo(Triplet<A, B, C> o) { int c = first.compareTo(o.first); if (c != 0) return c; c = second.compareTo(o.second); return c != 0 ? c : third.compareTo(o.third); }
            public String toString() { return "(" + first + "," + second + "," + third + ")"; }
        }
        // Purpose: Generic ordered quadruple, comparable field-by-field | Input: A first, B second, C third, D fourth | Output: Quadruple instance
        static class Quadruple<A extends Comparable<A>, B extends Comparable<B>, C extends Comparable<C>, D extends Comparable<D>> implements Comparable<Quadruple<A, B, C, D>> {
            A first; B second; C third; D fourth;
            public Quadruple(A a, B b, C c, D d) { this.first = a; this.second = b; this.third = c; this.fourth = d; }
            public int compareTo(Quadruple<A, B, C, D> o) { int c = first.compareTo(o.first); if (c != 0) return c; c = second.compareTo(o.second); if (c != 0) return c; c = third.compareTo(o.third); return c != 0 ? c : fourth.compareTo(o.fourth); }
            public String toString() { return "(" + first + "," + second + "," + third + "," + fourth + ")"; }
        }
        // Purpose: Weighted graph edge, comparable by weight (for MST/Dijkstra style sorting) | Input: int from, int to, long weight | Output: Edge instance
        static class Edge implements Comparable<Edge> {
            int from, to; long weight;
            public Edge(int from, int to, long weight) { this.from = from; this.to = to; this.weight = weight; }
            public int compareTo(Edge o) { return Long.compare(weight, o.weight); }
            public String toString() { return from + "->" + to + " (w=" + weight + ")"; }
        }
        // Purpose: Generic tree/graph node holding an int value and children indices | Input: int value | Output: Node instance
        static class Node {
            int val; List<Node> children = new ArrayList<>();
            public Node(int val) { this.val = val; }
            public String toString() { return "Node(" + val + ")"; }
        }
        // Purpose: Search state for BFS/Dijkstra style algorithms, comparable by cost (for PriorityQueue use) | Input: int node, long cost | Output: State instance
        static class State implements Comparable<State> {
            int node; long cost;
            public State(int node, long cost) { this.node = node; this.cost = cost; }
            public int compareTo(State o) { return Long.compare(cost, o.cost); }
            public String toString() { return "State(node=" + node + ",cost=" + cost + ")"; }
        }
    }

    // ============================================================
    // Constants (Class: Const)
    // Purpose: Frequently used competitive programming constants
    // Time Complexity: N/A (compile-time constants)
    // Typical Use Cases: Grid direction arrays, infinity sentinels, geometry constants
    // ============================================================
    static class Const {
        public static final long INF = Long.MAX_VALUE / 2;
        public static final long NEG_INF = Long.MIN_VALUE / 2;
        public static final long MOD = 1_000_000_007L;
        public static final long MOD2 = 998_244_353L;
        public static final double EPS = 1e-9;
        public static final double PI = Math.PI;
        // 4-directional moves (up, down, left, right)
        public static final int[] dx = {-1, 1, 0, 0};
        public static final int[] dy = {0, 0, -1, 1};
        // 8-directional moves (includes diagonals)
        public static final int[] dx8 = {-1, -1, -1, 0, 0, 1, 1, 1};
        public static final int[] dy8 = {-1, 0, 1, -1, 1, -1, 0, 1};
        // Knight moves on a chessboard
        public static final int[] knightDx = {-2, -2, -1, -1, 1, 1, 2, 2};
        public static final int[] knightDy = {-1, 1, -2, 2, -2, 2, -1, 1};
    }

    // ============================================================
    // Binary Search Utilities (Class: BS)
    // Purpose: Generic binary/ternary search templates including search-on-answer
    // Time Complexity: O(log N) for range search, O(log((hi-lo)/eps)) for ternary search
    // Typical Use Cases: Finding boundaries in sorted data, minimizing/maximizing over a monotonic predicate
    // ============================================================
    static class BS {
        // Purpose: Find lower bound index (first index where element >= target) in a sorted long array | Input: long[] sortedArray, long target | Output: int
        public static int lowerBound(long[] a, long x) { int l = 0, h = a.length; while (l < h) { int m = (l + h) / 2; if (a[m] >= x) h = m; else l = m + 1; } DBG.log("BS.lowerBound for " + x, l); return l; }
        // Purpose: Find upper bound index (first index where element > target) in a sorted long array | Input: long[] sortedArray, long target | Output: int
        public static int upperBound(long[] a, long x) { int l = 0, h = a.length; while (l < h) { int m = (l + h) / 2; if (a[m] > x) h = m; else l = m + 1; } DBG.log("BS.upperBound for " + x, l); return l; }
        // Purpose: Find smallest value in [lo, hi] for which a monotonic predicate first becomes true | Input: long lo, long hi, predicate | Output: long (hi+1 if never true)
        public static long firstTrue(long lo, long hi, java.util.function.LongPredicate pred) { long res = hi + 1; while (lo <= hi) { long mid = lo + (hi - lo) / 2; if (pred.test(mid)) { res = mid; hi = mid - 1; } else lo = mid + 1; } DBG.log("BS.firstTrue [" + lo + "," + hi + "]", res); return res; }
        // Purpose: Find largest value in [lo, hi] for which a monotonic predicate is still true | Input: long lo, long hi, predicate | Output: long (lo-1 if never true)
        public static long lastTrue(long lo, long hi, java.util.function.LongPredicate pred) { long res = lo - 1; while (lo <= hi) { long mid = lo + (hi - lo) / 2; if (pred.test(mid)) { res = mid; lo = mid + 1; } else hi = mid - 1; } DBG.log("BS.lastTrue [" + lo + "," + hi + "]", res); return res; }
        // Purpose: Binary search on answer: find minimal feasible value satisfying a monotonic feasibility check (alias of firstTrue) | Input: long lo, long hi, predicate | Output: long
        public static long searchOnAnswer(long lo, long hi, java.util.function.LongPredicate feasible) { long res = firstTrue(lo, hi, feasible); DBG.log("BS.searchOnAnswer [" + lo + "," + hi + "]", res); return res; }
        // Purpose: Ternary search for the maximum of a unimodal function over [lo, hi] | Input: double lo, double hi, function | Output: double x at maximum
        public static double ternarySearch(double lo, double hi, java.util.function.DoubleUnaryOperator f) { for (int it = 0; it < 200 && hi - lo > Const.EPS; it++) { double m1 = lo + (hi - lo) / 3, m2 = hi - (hi - lo) / 3; if (f.applyAsDouble(m1) < f.applyAsDouble(m2)) lo = m1; else hi = m2; } double res = (lo + hi) / 2; DBG.log("BS.ternarySearch Result", res); return res; }
    }

public static void main(String[] args) {

        IO in = new IO();
        PrintWriter out = new PrintWriter(System.out);

        // CALL SYNTAX: Gen Class
        // int[] arr = Gen.iArr(size, minVal, maxVal);
        // String str = Gen.str(length);

        // CALL SYNTAX: IO Class
        // int n = IO.i();
        // long val = IO.l();
        // String s = IO.next();
        // String line = IO.line();
        // int[] arr = IO.iArr(size);
        // long[] lArr = IO.lArr(size);
        // String[] sArr = IO.sArr(size);

        out.flush();

    }
}
