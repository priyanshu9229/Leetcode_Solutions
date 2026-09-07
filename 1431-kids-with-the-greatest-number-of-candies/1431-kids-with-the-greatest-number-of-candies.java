class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        ArrayList<Boolean> ans = new ArrayList<>();
        Boolean res = false;
        int maxCandy = 0;
        for(int i = 0; i < candies.length; i++) {
            if(candies[i] > maxCandy) maxCandy = candies[i]; 
        }
        
        for(int i = 0; i < candies.length; i++) {
            if(candies[i] + extraCandies >= maxCandy)
                ans.add(true);
            else ans.add(false);
        }
        return ans;

        
    }
}