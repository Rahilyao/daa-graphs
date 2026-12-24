# Task 3. Course Schedule (LeetCode 207)

## 1. Problem link and summary
https://leetcode.com/problems/course-schedule/

There are `numCourses` courses. A pair `[a, b]` means course `b` must be taken before course `a`. We must say whether all courses can be completed.

## 2. Graph model
- **Vertex:** a course.
- **Directed edge `b → a`:** `b` is required before `a`.
- All courses can be completed exactly when the graph has **no directed cycle**.

In a cycle such as `1 → 2 → 3 → 1`, each course waits for another course in the same cycle, so none of them can ever be first.

## 3. Chosen algorithm
**Kahn's algorithm (BFS with in-degrees).** The in-degree of a course is the number of prerequisites not yet completed. Courses with in-degree 0 can be taken now. It is iterative, so there is no recursion limit. DFS with three visit states is the alternative.

## 4. Worked trace

### Possible schedule
`numCourses = 4`, `prerequisites = [[1,0],[2,0],[3,1],[3,2]]`
```mermaid
graph LR
  0 --> 1
  0 --> 2
  1 --> 3
  2 --> 3
```
| Taken course | in-degree [0,1,2,3] | Queue | taken |
|---|---|---|---|
| start | [0,1,1,2] | 0 | 0 |
| 0 | [0,0,0,2] | 1, 2 | 1 |
| 1 | [0,0,0,1] | 2 | 2 |
| 2 | [0,0,0,0] | 3 | 3 |
| 3 | [0,0,0,0] | empty | 4 |

`taken = 4 = numCourses`, so the answer is **true**.

### Impossible schedule
`numCourses = 4`, `prerequisites = [[1,0],[2,1],[3,2],[1,3]]`
```mermaid
graph LR
  0 --> 1
  1 --> 2
  2 --> 3
  3 --> 1
```
| Taken course | in-degree [0,1,2,3] | Queue | taken |
|---|---|---|---|
| start | [0,2,1,1] | 0 | 0 |
| 0 | [0,1,1,1] | empty | 1 |

The queue is empty but only 1 of 4 courses was taken. Courses 1, 2, 3 form a cycle, so the answer is **false**.

## 5. Correctness
A course enters the queue only after all its prerequisites are taken, so the order produced is valid. Every directed acyclic graph has a vertex with in-degree 0, and removing it leaves an acyclic graph, so without cycles all courses get processed. A vertex on a cycle always has an incoming edge from another unprocessed vertex of that cycle, so its in-degree never becomes 0. Therefore `taken < numCourses` means there is a cycle.

## 6. Complexity (V courses, E prerequisites)
- **Time: O(V + E).** Building the graph is O(V + E); each vertex and each edge is processed at most once.
- **Auxiliary space: O(V + E)** for the adjacency list, in-degree array and queue.

## 7. Edge cases and tests
| numCourses, prerequisites | Case | Expected |
|---|---|---|
| 4, `[[1,0],[2,0],[3,1],[3,2]]` | acyclic | true |
| 4, `[[1,0],[2,1],[3,2],[1,3]]` | cycle | false |
| 1, `[]` | one course | true |
| 3, `[]` | no prerequisites | true |
| 1, `[[0,0]]` | self-loop | false |
| 4, `[[1,0],[3,2]]` | disconnected graph | true |

Code: [Solution.java](Solution.java). Run tests: `javac Solution.java Test.java && java Test`

## 8. Evidence and video
![LeetCode Accepted](accepted.png)

Video: VIDEO_LINK_HERE

---

**AI assistance:** Claude (Anthropic) was used to help prepare the code and this explanation.
