// class Solution {
//     public int secondsBetweenTimes(String startTime, String endTime) {
//         int start = Integer.parseInt(startTime.substring(0,2))*3600
//                     + Integer.parseInt(startTime.substring(3,5))*60
//                     + Integer.parseInt(startTime.substring(6,8))*1;

//         int end = Integer.parseInt(endTime.substring(0,2))*3600
//                   + Integer.parseInt(endTime.substring(3,5))*60
//                   + Integer.parseInt(endTime.substring(6,8))*1;
//         return end - start;
//     }
// }

class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        return toSeconds(endTime) - toSeconds(startTime);
    }

    private int toSeconds(String time) {
        int h = Integer.parseInt(time.substring(0, 2));
        int m = Integer.parseInt(time.substring(3, 5));
        int s = Integer.parseInt(time.substring(6, 8));
        return h * 3600 + m * 60 + s;
    }
}