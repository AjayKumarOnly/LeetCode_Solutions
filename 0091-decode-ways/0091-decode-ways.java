class Solution {
    public int numDecodings(String s) {
        Integer[] dp = new Integer[s.length()];
        return helper(0,s,dp);
    }
    private int helper(int i , String s, Integer[] dp){
        if(i == s.length()) return 1;
        if(s.charAt(i) == '0') return 0;
        if(dp[i] != null) return dp[i];

        int ways = helper(i+1,s,dp); // pick 1 character 
        if(i+1 < s.length() && Integer.parseInt(s.substring(i,i+2)) <= 26){
            ways += helper(i+2,s,dp); // pick 2 characters
        }
        return dp[i] = ways;
    }
}