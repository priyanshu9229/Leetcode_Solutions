// class Solution {
// public:
//     vector<int> leftRightDifference(vector<int>& nums) {
//         int n = nums.size();

//         vector<int> rightSum;
//         vector<int> leftSum;

//         leftSum.push_back(0);
//         int sum = 0;
//         for(int i = 0; i < n-1; i++) {
//             sum += nums[i];
//             leftSum.push_back(sum);
//         }

//         sum = 0;
//         rightSum.push_back(0);
//         for(int j = n-1; j >= 1; j--) {
//             sum += nums[j];
//             rightSum.insert(rightSum.begin(), sum);
//         }

//         vector<int> ans;
//         for(int i = 0; i < n; i++) {
//             ans.push_back(abs(rightSum[i]-leftSum[i]));
//         }
//         return ans;
//     }
// };

//optimized
#include <vector>
#include <cmath>

using namespace std;

class Solution {
public:
    vector<int> leftRightDifference(vector<int>& nums) {
        int n = nums.size();
        vector<int> leftSum(n, 0);
        vector<int> rightSum(n, 0);
        
        // 1. Calculate leftSum linearly
        int currentLeftSum = 0;
        for (int i = 0; i < n; i++) {
            leftSum[i] = currentLeftSum;
            currentLeftSum += nums[i];
        }
        
        // 2. Calculate rightSum linearly from right to left using normal push_back (O(N))
        int currentRightSum = 0;
        for (int i = n - 1; i >= 0; i--) {
            rightSum[i] = currentRightSum;
            currentRightSum += nums[i];
        }

        // 3. Size the answer vector correctly to avoid crashes
        vector<int> ans(n);
        for(int i = 0; i < n; i++) {
            ans[i] = abs(rightSum[i] - leftSum[i]);
        }
        
        return ans;
    }
};
