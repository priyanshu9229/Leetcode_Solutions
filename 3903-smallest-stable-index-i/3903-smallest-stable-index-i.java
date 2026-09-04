class Solution {
    public int firstStableIndex(int[] nums, int k) {
        for(int i = 0; i < nums.length; i++) {
            int max = Arrays.stream(nums,0,i+1).max().getAsInt();
            int min =  Arrays.stream(nums,i,nums.length).min().getAsInt();
            if(max-min <= k) return i;

        }
        return -1;

    }
}


// Solve by using methods, till now i have no idea of prefix sum conncept , so time complexity is more 