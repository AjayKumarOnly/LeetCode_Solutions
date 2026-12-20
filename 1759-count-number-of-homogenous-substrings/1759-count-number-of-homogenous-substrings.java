class Solution {
    public int countHomogenous(String s) {
        int MOD = 1000000007;
        int curr = 0 , ans = 0;
        for(int i=0;i<s.length();i++){
            if(i == 0 || s.charAt(i) == s.charAt(i-1)){
                curr++;
            }else curr = 1;
            ans = (ans + curr) % MOD;
        }
        return ans;
    }
}