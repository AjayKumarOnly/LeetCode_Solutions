class Solution {
    public int numDecodings(String s) {
        //int[] dp = new int[s.length()+1];
        int past = 1, prev = (s.charAt(0) == '0') ? 0 : 1;
        //if(s.length() == 0 || s.charAt(0) == '0' ) return 0;
        for (int i = 1; i < s.length(); i++) {
            int curr = 0;
            if (s.charAt(i) != '0') {
                curr += prev;
            }
            int twoDigit = Integer.parseInt(s.substring(i - 1, i + 1));
            if (s.charAt(i-1)!= '0' && twoDigit <= 26) {
                curr += past;
            }
            past = prev;
            prev = curr;
        }
        return prev;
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