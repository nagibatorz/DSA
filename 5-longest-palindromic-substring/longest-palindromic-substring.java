class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        if(n == 1) return s;
        int l = 0;
        int resLen = 0;
        boolean[][] dp = new boolean[n][n];
        for(int i = n-1; i >= 0; i--){
            for(int j = i; j < n; j++){
                if(s.charAt(i) == s.charAt(j)
                && ((j - i <= 2 || dp[i+1][j-1]))){
                    dp[i][j] = true;
                    if(resLen < (j-i+1)){
                        l = i;
                        resLen = j - i + 1;
                    }
                }
            }
        }
        return s.substring(l, l + resLen);
    }
}