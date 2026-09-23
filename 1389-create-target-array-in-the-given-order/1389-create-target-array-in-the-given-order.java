class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < nums.length; i++) {
            list.add(index[i], nums[i]);
        }
        return list.stream().mapToInt(Integer::intValue).toArray(); 

    }
}


/*class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        ArrayList<Integer> target = new ArrayList<>();

        for(int i=0;i<nums.length;i++){
            
                target.add(index[i],nums[i]);
        }
      int[] result = new int[target.size()];
      for(int k=0;k<target.size();k++){
        result[k] = target.get(k);
      }
      return result;
        
    }
} */