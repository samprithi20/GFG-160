class Solution:
    def sumClosest(self, arr, target):
        n = len(arr)
        if n < 2:
            return []
        minDiff = float('inf')
        left = 0
        right = n - 1
        res = []
        arr.sort()
        
        while left < right:
            sum = arr[left] + arr[right]
            
            if(abs(sum - target) < minDiff):
                minDiff = abs(sum - target)
                res = [arr[left], arr[right]]
            
            if sum < target:
                left += 1
            elif sum > target:
                right -= 1
            else:
                return res
        return res