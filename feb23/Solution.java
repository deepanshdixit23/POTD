class Solution {
    public static ArrayList<Integer> findUnion(int[] a, int[] b) {
        // code here
        
        HashSet<Integer> set = new HashSet<>();
        
        for(int i = 0 ; i < a.length; i ++){
            if(!set.contains(a[i])) set.add(a[i]);
        }
        
        
         for(int i = 0 ; i < b.length; i ++){
            if(!set.contains(b[i])) set.add(b[i]);
        }
        
        
        
        ArrayList<Integer> list = new ArrayList<>(set);

        return list;
    }
}
