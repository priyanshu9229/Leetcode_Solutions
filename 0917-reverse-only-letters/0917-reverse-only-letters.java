class Solution {
    public String reverseOnlyLetters(String s) {
        char arr[] = new char[s.length()];
        for(int i = 0; i < s.length(); i++) {
            arr[i] = s.charAt(i);
        }
        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            if (Character.isLetter(arr[i]) && Character.isLetter(arr[j])) {
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            } 
            else if (!Character.isLetter(arr[i])) {
                i++;
            } 
            else {
                j--;
            }
        }
        return new String(arr);
    }
}