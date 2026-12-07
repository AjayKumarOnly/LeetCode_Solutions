class Solution {
    public int numDecodings(String s) {
        int[] dp = new int[s.length()+1];
        dp[0] = 1;
        for(int i = 1; i <= s.length() ; i++){
            if(s.charAt(i-1) != '0') {
                dp[i] = dp[i-1];
            }
            if(i > 1 && s.charAt(i-2) != '0'){
                int twoDigit = Integer.parseInt(s.substring(i-2,i));
                if(twoDigit <= 26){
                    dp[i] += dp[i-2];
                }
            }
        }
        return dp[s.length()];
    }
}

// class Solution {
//     public int numDecodings(String s) {
//         Integer[] dp = new Integer[s.length()];
//         return helper(0,s,dp);
//     }
//     private int helper(int i , String s, Integer[] dp){
//         if(i == s.length()) return 1; // single character
//         if(s.charAt(i) == '0') return 0;
//         if(dp[i] != null) return dp[i];

//         int ways = helper(i+1,s,dp); // pick 1 character 
//         if(i+1 < s.length() && Integer.parseInt(s.substring(i,i+2)) <= 26){
//             ways += helper(i+2,s,dp); // pick 2 characters
//         }
//         return dp[i] = ways;
//     }
// }
// Time Complexity: O(n) — Each index is computed at most once using memoization. Each computation performs constant-time operations.

// Space Complexity: O(n) — O(n) for the DP array and O(n) for the recursion stack.