class Solution {

    public int longestConsecutive(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for(int num : arr){
            set.add(num);
        }
        int ans = 0;
        int len = 0;
        
        for(int i = 0; i < arr.length;i++){
            if(!set.contains(arr[i] - 1)){
                int j = arr[i];
                
                while(set.contains(j)){
                    j += 1;
                }
                len = j - arr[i];
                
                ans = Math.max(ans, len);
            }
        }
        return ans;
    }
}