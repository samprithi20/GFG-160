class Solution:
    def countPairs(self, arr: list[int], target: int) -> int:
        n = len(arr)
        arr.sort()
        l = 0
        r = n - 1
        count = 0
        while l < r:
            if arr[l] + arr[r] >= target:
                r -= 1
            elif arr[l] + arr[r] < target:
                count += (r - l)
                l += 1
        return count