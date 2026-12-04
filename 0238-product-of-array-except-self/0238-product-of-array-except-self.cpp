class Solution {
public:
    vector<int> productExceptSelf(vector<int>& nums) {
        int n = nums.size();
        vector<int> result(n);

        int leftproduct = 1;
        int rightproduct = 1;

        for(int i = 0; i<n;i++){
            result[i]=leftproduct;
            leftproduct = leftproduct*nums[i];
        }  

         for(int i = n-1; i>=0;i--){
            result[i]=result[i]*rightproduct;
            rightproduct = rightproduct*nums[i];
         }
          return result;
    }
    
};