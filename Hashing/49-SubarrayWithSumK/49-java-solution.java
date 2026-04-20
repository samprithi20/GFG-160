class Solution {
    public int cntSubarrays(int[] arr, int k) {
        // code here
        int currSum = 0;
        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for(int num : arr){
            currSum += num;
            if(currSum == k){
                count++;
            }
            if(map.containsKey(currSum - k)){
                count += map.get(currSum - k);
            }
            map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        }
        return count;
    }
}