class Solution:
    def countPairs(self, arr, target): 
        #  Code Here
        n = len(arr)
        count = 0
        left = 0
        right = n - 1
        while(left < right):
            sum = arr[left] + arr[right]
            if sum < target:
                left += 1
            elif sum > target:
                right -= 1
            else:
                if arr[left] == arr[right]:
                    k = right - left + 1
                    count += (k * (k - 1) // 2)
                    break
                cnt1 = 1
                while left + 1 < right and arr[left] == arr[left + 1]:
                    cnt1 += 1
                    left += 1
                cnt2 = 1
                while right - 1 > left and arr[right] == arr[right - 1]:
                    cnt2 += 1
                    right -= 1
                
                count += cnt1 * cnt2
                left += 1
                right -= 1
        
        return count
                