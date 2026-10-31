class Solution {
public:
    vector<int> leftRightDifference(vector<int>& nums) {
        int n = nums.size();
        vector<int> rightSum;
        vector<int> leftSum;
        leftSum.push_back(0);
        int sum = 0;
        for(int i = 0; i < n-1; i++) {
            sum += nums[i];
            leftSum.push_back(sum);
        }
        sum = 0;
        rightSum.push_back(0);
        for(int j = n-1; j >= 1; j--) {
            sum += nums[j];
            rightSum.insert(rightSum.begin(), sum);
        }

        vector<int> ans;
        for(int i = 0; i < n; i++) {
            ans.push_back(abs(rightSum[i]-leftSum[i]));
        }
        return ans;
    }
};