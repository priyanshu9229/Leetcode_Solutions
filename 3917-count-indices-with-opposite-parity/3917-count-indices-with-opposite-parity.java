class Solution { 
    public int[] countOppositeParity(int[] nums) { 
        int[] ans = new int[nums.length]; 
        
        for(int i = 0; i < nums.length - 1; i++) { 
            int score = 0; 
            
            for(int j = i + 1; j < nums.length; j++) { 
               
                if(nums[i] % 2 == 0 && nums[j] % 2 != 0) { 
                    score++; 
                } else if(nums[i] % 2 != 0 && nums[j] % 2 == 0) { 
                    score++; 
                } 
            } 
            ans[i] = score; 
        } 
        return ans; 
    } 
}
