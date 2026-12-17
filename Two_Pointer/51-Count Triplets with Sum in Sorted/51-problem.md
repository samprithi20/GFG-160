# Count Triplets with Given Sum in a Sorted Array

---

## Problem Statement

Given a sorted array `arr[]` and a `target` value, the task is to count the number of triplets `(i, j, k)` of valid indices such that:
- `arr[i] + arr[j] + arr[k] = target`
- `i < j < k`

---

## Examples

### Example 1:
**Input:**  
`arr[] = [-3, -1, -1, 0, 1, 2]`, `target = -2`  
**Output:**  
`4`  
**Explanation:**  
Four triplets that add up to `-2` are:
- `arr[0] + arr[3] + arr[4] = (-3) + 0 + (1) = -2`
- `arr[0] + arr[1] + arr[5] = (-3) + (-1) + (2) = -2`
- `arr[0] + arr[2] + arr[5] = (-3) + (-1) + (2) = -2`
- `arr[1] + arr[2] + arr[3] = (-1) + (-1) + (0) = -2`

---

### Example 2:
**Input:**  
`arr[] = [-2, 0, 1, 1, 5]`, `target = 1`  
**Output:**  
`0`  
**Explanation:**  
There is no triplet whose sum is equal to `1`.

---

## Constraints

- `3 ≤ arr.size() ≤ 10⁴`
- `-10⁵ ≤ arr[i], target ≤ 10⁵`

---

## Expected Time and Space Complexity

- **Time Complexity:** `O(n²)`
- **Auxiliary Space:** `O(1)`