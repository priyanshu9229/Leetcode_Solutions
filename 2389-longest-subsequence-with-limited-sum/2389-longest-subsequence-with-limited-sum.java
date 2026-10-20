/*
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
*/

// Binary search approach

import java.util.Arrays;

class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        int n = nums.length;
        int m = queries.length;
        int[] ans = new int[m];
        
        // 1. Sort the numbers to greedily pick the smallest elements
        Arrays.sort(nums);
        
        // 2. Build the prefix sum array in-place to save space
        for (int i = 1; i < n; i++) {
            nums[i] += nums[i - 1];
        }
        
        // 3. Use binary search to find the maximum elements for each query
        for (int j = 0; j < m; j++) {
            int idx = Arrays.binarySearch(nums, queries[j]);
            
            if (idx >= 0) {
                // Element found, we can take up to idx + 1 elements
                ans[j] = idx + 1;
            } else {
                // Element not found, Arrays.binarySearch returns (-insertion_point - 1)
                int insertionPoint = -(idx + 1);
                ans[j] = insertionPoint;
            }
        }
        
        return ans;
    }
}


