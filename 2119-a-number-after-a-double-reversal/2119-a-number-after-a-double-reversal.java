// class Solution {
//     public boolean isSameAfterReversals(int num) {
//         String str = String.valueOf(num);

//         String reversed = new StringBuilder(str).reverse().toString();
//         int reversedNumInt = Integer.parseInt(reversed);
//         String str1 = String.valueOf(reversedNumInt);
//         String reversed2 = new StringBuilder(str1).reverse().toString();

//         return (str.equals(reversed2));
//     }
// }


class Solution {
    public boolean isSameAfterReversals(int num) {
        if(num%10==0 && num!=0)
            return false;
        return true;
    }
}
