class Solution {
    public int distanceTraveled(int mainTank, int additionalTank) {
        int totalFuel = 0;
        
        while (mainTank >= 5) {
            mainTank -= 5;
            totalFuel += 5;
            if (additionalTank > 0) {
                additionalTank--;
                mainTank += 1;
            }
        }
        totalFuel += mainTank;
        
        return totalFuel * 10;
    }
}
