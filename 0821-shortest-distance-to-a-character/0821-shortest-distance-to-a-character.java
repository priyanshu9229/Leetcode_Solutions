class Solution {
    public int[] shortestToChar(String s, char c) {
        int n=s.length();
        int[] ans =new int[n];
        int l=-100000;
        int r=100000;
        
        for(int i=0;i<n;i++){
            if(s.charAt(i) == c){
                r=i;
                break;
            }
        }

        for(int i=0;i<n;i++){
            ans[i]= Math.min(i-l ,r-i);
            if(i==r){
                l=r;
                r=100000;
                for(int j=i+1;j<n;j++){
                    if(s.charAt(j) == c){
                    r=j;
                    break;
                    }
                }
            }
        }
        return ans;
    }
}