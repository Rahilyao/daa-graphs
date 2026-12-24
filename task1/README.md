# Task 1. Number of Islands (LeetCode 200)

## 1. Problem link and summary
https://leetcode.com/problems/number-of-islands/

We get a grid of `"1"` (land) and `"0"` (water). We must count the groups of land cells that are connected horizontally or vertically.

## 2. Graph model
- **Vertex:** every land cell `(row, col)`.
- **Edge:** two land cells that are neighbours up, down, left or right.
- **Island:** a connected component of this graph.

The graph is **implicit**: we never build an adjacency list. The neighbours of `(r, c)` are computed when needed: `(r-1,c)`, `(r+1,c)`, `(r,c-1)`, `(r,c+1)`. We only check that they are inside the grid and are land.

Diagonal cells are **not** connected because the problem defines adjacency only horizontally and vertically. Diagonal cells share a corner, not a side.

## 3. Chosen algorithm
Scan the grid. Each time we find unvisited land, add 1 to the answer and run **BFS** to visit the whole island. Visited cells are changed to `"0"` (this modifies the input grid).

DFS would also work. BFS was chosen because it uses a queue and cannot overflow the call stack on a large island.

## 4. Worked trace
```
     c0 c1 c2 c3 c4
r0    1  1  .  .  .
r1    1  .  .  1  1
r2    .  .  1  .  1
r3    .  .  .  .  .
```
BFS for the first island, starting at (0,0):

| Step | Cell taken from queue | New cells found | Queue after step |
|---|---|---|---|
| start | - | (0,0) | (0,0) |
| 1 | (0,0) | (1,0), (0,1) | (1,0), (0,1) |
| 2 | (1,0) | none | (0,1) |
| 3 | (0,1) | none | empty |

Visited cells after this traversal (`V`):
```
     c0 c1 c2 c3 c4
r0    V  V  .  .  .
r1    V  .  .  1  1
r2    .  .  1  .  1
r3    .  .  .  .  .
```
The scan continues:
- (1,3) is unvisited land, so count = 2. BFS visits (1,3), (1,4), (2,4).
- (2,2) is unvisited land, so count = 3. It touches (1,3) only diagonally, so it is a separate island.

**Answer: 3**

## 5. Correctness
BFS starting at a land cell visits exactly the cells reachable from it, which is its whole island. All of them are marked, so the outer scan can never start a second BFS on the same island. The scan checks every cell, so no island is missed. Therefore each island is counted exactly once.

## 6. Complexity (m rows, n columns)
- **Time: O(m·n).** The scan looks at each cell once. Each land cell enters the queue at most once and checks 4 neighbours.
- **Auxiliary space: O(m·n)** as a worst-case upper bound for the queue. No separate visited array is needed.

## 7. Edge cases and tests
| Grid rows | Case | Expected |
|---|---|---|
| `11000, 10011, 00101, 00000` | several islands | 3 |
| `000, 000` | all water | 0 |
| `111, 111` | one large island | 1 |
| `10, 01` | diagonal only | 2 |

Code: [Solution.java](Solution.java). Run tests: `javac Solution.java Test.java && java Test`

## 8. Evidence and video
![LeetCode Accepted](accepted.png)

Video: VIDEO_LINK_HERE

---

**AI assistance:** Claude (Anthropic) was used to help prepare the code and this explanation.
