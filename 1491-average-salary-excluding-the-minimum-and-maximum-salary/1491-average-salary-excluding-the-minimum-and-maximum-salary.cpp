/*
class Solution {
public:
    double average(vector<int>& salary) {
        int n = salary.size();
        double sum = 0;
        sort(salary.begin(), salary.end());
        for(int i = 1; i < n-1; i++) {
            sum += salary[i];
        }
        return sum/(n-2);
        
    }
};
*/


//M2--

class Solution {
public:
    double average(vector<int>& salary) {
        int n = salary.size();
        double sum = 0;
        int min = INT_MAX;
        int max = INT_MIN;

        for(int i = 0; i < n; i++) {
            sum += salary[i];
            if(salary[i] < min) min = salary[i];
            if(salary[i] > max) max = salary[i];

        }
        return (sum-min-max)/(n-2);
        
    }
};
