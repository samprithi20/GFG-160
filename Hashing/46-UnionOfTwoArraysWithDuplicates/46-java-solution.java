class Solution {
    public static ArrayList<Integer> findUnion(int[] a, int[] b) {
        HashSet<Integer> st = new HashSet<>();
        
        for(int i = 0; i < a.length; i++){
            st.add(a[i]);
        }
        
        for(int i = 0; i < b.length; i++){
            st.add(b[i]);
        }
        
        ArrayList<Integer> res = new ArrayList<>();
        for(int num : st){
            res.add(num);
        }
        
        return res;
    }
}