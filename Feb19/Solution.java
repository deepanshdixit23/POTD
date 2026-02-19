
class Solution {
    public ArrayList<Integer> missingRange(int[] arr, int low, int high) {
        
        
        
        HashSet<Integer> set = new HashSet<>();
        
      for (int num : arr) {
    if (num >= low && num <= high) {
        set.add(num);
    }
}

        
    
          
          ArrayList<Integer> list = new ArrayList<>();
          
          for (int i = low; i <= high; i++) {
            if (!set.contains(i)) {
                list.add(i);
            }
          }
          
        return list;
        
        
    }
}