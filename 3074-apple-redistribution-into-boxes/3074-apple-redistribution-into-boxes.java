class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int sum = 0;
        int boxes = 0;
        int capacitySum = 0;
        for(int i = 0; i < apple.length; i++) {
            sum += apple[i];
        }
        Arrays.sort(capacity);
        for(int j = capacity.length - 1; j >= 0; j--) {
            capacitySum += capacity[j];
            boxes++;
            if(capacitySum >= sum) break;
        }
        return boxes;
    }
}