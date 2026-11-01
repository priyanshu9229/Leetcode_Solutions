class Solution {
public:
    int minMoves(vector<int>& nums) {
        // Step 1: Find the minimum value in the array
        int minVal = nums[0];
        for (int i = 1; i < nums.size(); i++) {
            if (nums[i] < minVal) {
                minVal = nums[i];
            }
        }
        
        // Step 2: Calculate the total moves needed
        int moves = 0;
        for (int i = 0; i < nums.size(); i++) {
            moves += (nums[i] - minVal);
        }
        
        return moves;
    }
};
