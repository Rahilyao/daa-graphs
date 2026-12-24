# Task 2. Rotting Oranges (LeetCode 994)

## 1. Problem link and summary
https://leetcode.com/problems/rotting-oranges/

In the grid, `0` is empty, `1` is a fresh orange, `2` is a rotten orange. Every minute a rotten orange infects its fresh neighbours. We need the minimum number of minutes until no fresh orange is left, or `-1` if that is impossible.

## 2. Graph model
- **Vertex:** every cell that contains an orange.
- **Edge:** two oranges that are neighbours up, down, left or right.
- The answer is the largest shortest distance from a fresh orange to its **nearest** rotten orange.

## 3. Chosen algorithm
**Multi-source BFS.** All rotten oranges are put in the queue before BFS starts, because they all start spreading at minute 0. Running BFS from them one after another would treat some sources as starting later and could give wrong times.

One BFS level equals one minute. We also count fresh oranges, so at the end we know whether any was unreachable.

## 4. Worked trace
`R` = rotten, `F` = fresh, `.` = empty. Two oranges are rotten at the start.
```
Minute 0          Minute 1          Minute 2
R F F .           R R F .           R R R .
F F . F           R F . R           R R . R
. F F R           . F R R           . R R R
```
| Minute | Frontier in the queue | Fresh left |
|---|---|---|
| 0 | (0,0), (2,3) | 7 |
| 1 | (1,0), (0,1), (1,3), (2,2) | 3 |
| 2 | (1,1), (0,2), (2,1) | 0 |

**Answer: 2**

## 5. Correctness
BFS processes cells in order of increasing distance from the set of sources. So an orange is reached first at the earliest minute when rot can get to it: each minute the rot moves only one step, so it cannot arrive sooner. The last orange to be reached gives the minimum total time. If the queue becomes empty while fresh oranges remain, there is no path to them, so the answer is `-1`.

## 6. Complexity (m rows, n columns)
- **Time: O(m·n).** One scan of the grid, and each cell enters the queue at most once with 4 neighbour checks.
- **Auxiliary space: O(m·n)** for the queue in the worst case.

## 7. Edge cases and tests
| Grid | Case | Expected |
|---|---|---|
| `[[2,1,1,0],[1,1,0,1],[0,1,1,2]]` | two sources | 2 |
| `[[2,1,1],[1,1,0],[0,1,1]]` | one source | 4 |
| `[[2,1,1],[0,1,1],[1,0,1]]` | unreachable orange | -1 |
| `[[0,2]]` | no fresh oranges | 0 |
| `[[0]]` | empty cell | 0 |
| `[[1]]` | no rotten orange | -1 |

Code: [Solution.java](Solution.java). Run tests: `javac Solution.java Test.java && java Test`

## 8. Evidence and video
![LeetCode Accepted](accepted.png)

Video: VIDEO_LINK_HERE

---

**AI assistance:** Claude (Anthropic) was used to help prepare the code and this explanation.
