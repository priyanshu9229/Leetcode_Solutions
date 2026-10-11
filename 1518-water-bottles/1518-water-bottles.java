class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int totalDrunk = numBottles;
        int emptyBottles = numBottles;
        
        // You can keep exchanging as long as you have enough empty bottles
        while (emptyBottles >= numExchange) {
            int newBottles = emptyBottles / numExchange;
            totalDrunk += newBottles;
            
            // New empty bottles = leftover empty bottles + newly drunk bottles
            emptyBottles = (emptyBottles % numExchange) + newBottles;
        }
        
        return totalDrunk;
    }
}

// class Solution {
//     public int numWaterBottles(int numBottles, int numExchange) {
//         return numBottles + (numBottles - 1) / (numExchange - 1);
//     }
// }
