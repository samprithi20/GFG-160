class Solution {
    public ArrayList<ArrayList<String>> anagrams(String[] arr) {
        
        ArrayList<ArrayList<String>> res = new ArrayList<>();
        Map<String, Integer> mp = new HashMap<>();
        
        for(int i = 0; i < arr.length; i++){
            String key = getHash(arr[i]);
            
            
            if(!mp.containsKey(key)){
                mp.put(key,res.size());
                res.add(new ArrayList<>());
            }    
            
            res.get(mp.get(key)).add(arr[i]);
        }
        
        return res;
    }
    
    public String getHash(String s){
        StringBuilder hash = new StringBuilder();
        int freq[] = new int[26];
        
        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }
        
        for(int i = 0; i < 26; i++){
            hash.append(freq[i]);
            
        }
        return hash.toString();
    }
}
