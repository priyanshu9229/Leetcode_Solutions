class Solution {
    public String capitalizeTitle(String title) {
        String words[] = title.split(" ");
        String ans[] = new String[words.length];
        for(int i = 0; i < words.length; i++) {
            if(words[i].length() < 3) ans[i] = words[i].toLowerCase();
            else {
                ans[i] = words[i].substring(0, 1).toUpperCase() + (words[i].substring(1,words[i].length())).toLowerCase();  
                //(words[i].substring(1)).toLowerCase();  substring range , no need to add last condn if i dont write it automatically understand
            }

        }
    return String.join(" ",ans);
        
    }
}