class Solution {
    public int climbStairs(int n) {
        if(n <= 3) return n;
        int prev = 0, past = 1;
        int curr = 0;
        for(int i=4;i<=n;i++){
            curr = past + prev;
            prev = past;
            past = curr;
        }
        return curr;
    }
}