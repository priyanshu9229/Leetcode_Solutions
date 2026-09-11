class Solution {
    public int addedInteger(int[] nums1, int[] nums2) {
        if(nums1 == nums2) return 0;
        int max1 = 0;
        int max2 = 0;
        for(int i = 0; i < nums1.length; i++) {
            if(nums1[i] > max1) max1 = nums1[i];
        }
        for(int i = 0; i < nums2.length; i++) {
            if(nums2[i] > max2) max2 = nums2[i];
        }
        return max2 - max1;
    }
}