class Solution {
public:
    bool isMonotonic(vector<int>& nums) {
        int n = nums.size();

        bool Increasing = false;
        bool Decreasing = false;

        for(int i =0; i<n-1; i++) {
            if(nums[i] < nums[i+1])  Increasing = true;
            if(nums[i] > nums[i+1])  Decreasing = true;
        }

        if(Increasing && Decreasing) return false;
        return true;
    }

};