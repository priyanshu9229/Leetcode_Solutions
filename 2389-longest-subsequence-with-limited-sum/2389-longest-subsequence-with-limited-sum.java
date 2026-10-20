class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        int n = nums.length;
        Arrays.sort(nums);
        int[] cs = new int[n];  // cumulative sum
        int sum = 0;
        int ans[] = new int[queries.length];

        for(int i = 0; i < n; i++) {
            sum += nums[i];
            cs[i] = sum;
        }

        for(int j = 0; j < queries.length; j++) {
            for(int k = 0; k < n; k++) {
                if(cs[k] > queries[j] ) {
                ans[j] = k;
                break;
                }
                else ans[j] = k + 1;
            }
            
        }
        return ans;
    }
}