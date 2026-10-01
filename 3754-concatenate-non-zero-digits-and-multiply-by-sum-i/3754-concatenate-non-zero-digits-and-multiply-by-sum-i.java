// class Solution {
//     public long sumAndMultiply(int n) {
//         if(n == 0) return 0; 
//         String str = String.valueOf(n);
//         String ans = "";
//         int sum = 0;
//         for(int i = 0; i < str.length(); i++) {
//             sum += (str.charAt(i) - '0');
//             if(str.charAt(i) > '0') ans += str.charAt(i);
//         }
//         int res = Integer.parseInt(ans);
//         return 1L*res*sum;
//     }
// }


class Solution {
    public long sumAndMultiply(int n) {
        int x = 0;
        long sum = 0;
        int con = 1;
        while(n > 0) {
            int rem = n % 10;
            sum += rem;
            if(rem > 0) {
                x = rem * con + x;
                con = con * 10;
            }

            n = n / 10;
        }

        return x * sum;
    }
}