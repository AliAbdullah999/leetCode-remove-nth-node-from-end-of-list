# Remove Nth Node From End of List
This project provides a Java solution for the LeetCode problem:  
[Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)

## Problem Description
Given the head of a singly linked list, remove the nth node from the end of the list and return its head.

### Example 1
**Input:**
head = [1,2,3,4,5], n = 2

makefile
Copy code
**Output:**
[1,2,3,5]

makefile
Copy code

### Example 2
**Input:**
head = [1], n = 1

makefile
Copy code
**Output:**
[]

makefile
Copy code

### Example 3
**Input:**
head = [1,2], n = 1

makefile
Copy code
**Output:**
[1]

yaml
Copy code

## Constraints
- The number of nodes in the list is `sz`.
- `1 <= sz <= 30`
- `0 <= Node.val <= 100`
- `1 <= n <= sz`

---

## Implementation Details
- **Language:** Java
- **Approach:**
    1. Traverse the linked list and store each node in an `ArrayList`.
    2. Identify the node before the one to remove (`pointers.size() - n - 1`).
    3. Update its `next` pointer to skip the target node.
    4. Handle edge cases where the removed node is the head or the only node in the list.

---

## Files
- `Solution.java` → Contains:
    - `Solution` class with `removeNthFromEnd` method
    - `ListNode` class definition

---

## Testing
JUnit 5 test class is recommended. Example test cases include:
- Removing a middle node
- Removing the first node (head)
- Removing the last node
- Removing the only node

---

## How to Run
1. Compile the Java file:
   ```bash
   javac Solution.java
Run your tests with JUnit (or manually create a main method to test).

Complexity
Time Complexity: O(sz), where sz is the number of nodes.

Space Complexity: O(sz) due to the ArrayList storing node references