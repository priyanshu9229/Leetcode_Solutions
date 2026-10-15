// class Solution {
//     public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
//         int n = nums.length;
//         int m = queries.length;
//         int ans[] = new int[m];
//         for(int i = 0; i < m; i++) {
//             nums[queries[i][1]] +=  queries[i][0];
//             int sum = 0;
//             for(int j = 0; j < n; j++) {
//                 if(nums[j] % 2 == 0) sum += nums[j];
//             }
//             ans[i] = sum;
//         }
//         return ans;
//     }
// } 

//above solution is done by me

/*
optimized soln */

class Solution {
    public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
        int n = nums.length;
        int m = queries.length;

        int sum = 0;
        int ans[] = new int[m];

        for(int i = 0; i < n; i++) {
            if(nums[i] % 2 == 0) sum += nums[i];
        }

        for(int j = 0; j < m; j++) {
            int val = queries[j][0];
            int idx = queries[j][1];

            if(nums[idx] % 2 == 0) sum -= nums[idx];

            nums[idx] += val;

            if(nums[idx] % 2 == 0) sum += nums[idx];

            ans[j] = sum;
        }
        return ans;
    }
}
