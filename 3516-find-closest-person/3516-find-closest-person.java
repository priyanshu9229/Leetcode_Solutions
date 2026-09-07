class Solution {
    public int findClosest(int x, int y, int z) {
        int person = 1;
        if(Math.abs(y-z) < Math.abs(x-z)) person = 2;
        if(Math.abs(y-z) == Math.abs(x-z)) person = 0;
        return person; 
        
    }
}