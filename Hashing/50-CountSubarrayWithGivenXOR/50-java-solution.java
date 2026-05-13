class Solution {
    public long subarrayXor(int arr[], int k) {
        // code here
        HashMap<Integer, Integer> map = new HashMap<>();
        int res = 0;
        int prefixxor = 0;
        for(int i = 0; i < arr.length; i++){
            prefixxor = prefixxor ^ arr[i];
            res += map.getOrDefault(prefixxor ^ k, 0);
            if(prefixxor == k)res++;
            
            map.put(prefixxor, map.getOrDefault(prefixxor, 0) + 1);
        }
        return res;
        
    }
}