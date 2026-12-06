class Solution {
    public int fib(int n) {
        // bottom up approach 
        if(n <= 1) return n;
        int[] dp = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;

        for(int i = 2; i <= n; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
}


// class Solution {
//     // TOP DOWN Memozioation
//     Map<Integer,Integer> memoization = new HashMap<>();
//     public int fib(int n) {
//         if(n<=1) return n;
//         if(memoization.containsKey(n)) return memoization.get(n);
//         int res = fib(n-1) + fib(n-2);
//         memoization.put(n,res);
//         return res;
//     }
// }

// // normal resursion : TC ->  O(2^n) ; SP -> O(n);
// // memoization : TC ->  O(n) ; SP -> O(2n);