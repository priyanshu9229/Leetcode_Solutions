class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        int n = nums.size();
        sort(nums.begin(), nums.end(), [](int a, int b) {
            return abs(a) < abs(b);
        });

        long long prod = 1LL * nums[n - 1] * nums[n - 2];
        if(prod < 0) {
            return (prod * -100000LL);
        }
        else return (prod * 100000LL);
    }
};

//m2
/*
class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        
        int n = nums.size();
        int max1 = 0;
        int max2 = 0;

        int idx1 = -1;

        for(int i=0;i<n;i++){
            if(abs(nums[i])>abs(max1)){
                max1 = nums[i];
                idx1 = i;
            }
        }

        for(int i=0;i<n;i++){
            if(i!=idx1){
                if(abs(max2)<abs(nums[i])){
                    max2 = nums[i];
                }
            }
        }

        if(max1==0 || max2==0) return 0;

        return (long long)abs(max1)*abs(max2)*100000;
    }
};

*/