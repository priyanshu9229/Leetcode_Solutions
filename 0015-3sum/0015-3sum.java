class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            if(i > 0 && nums[i] == nums[i-1]) continue;
            int target = -nums[i];
            twoSum(nums, target, res, i + 1, n - 1);
        }
        return res;
    }

    private void twoSum(int[] nums, int target, List<List<Integer>> res, int i, int j) {
        while(i < j) {
            if(nums[i] + nums[j] > target) j--;
            else if(nums[i] + nums[j] < target) i++;
            else {
                while(i < j && nums[i] == nums[i+1]) i++;
                while(i < j && nums[j] == nums[j-1]) j--;
                 res.add(new ArrayList<>(Arrays.asList(-target, nums[i], nums[j])));
                i++;
                j--;
            }
            
        }
    }


}