class Solution {
    public int sumCounts(List<Integer> nums) {
        int totalSum = 0;
        int n = nums.size();
        
        // Iterate over all possible starting positions
        for (int i = 0; i < n; i++) {
            Set<Integer> distinctElements = new HashSet<>();
            
            // Iterate over all possible ending positions
            for (int j = i; j < n; j++) {
                distinctElements.add(nums.get(j));
                
                // Calculate the distinct count size
                int distinctCount = distinctElements.size();
                
                // Add the square of the distinct count to the total sum
                totalSum += distinctCount * distinctCount;
            }
        }
        
        return totalSum;
    }
}
