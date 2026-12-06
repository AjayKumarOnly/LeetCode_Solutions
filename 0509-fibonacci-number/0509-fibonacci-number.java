class Solution {
    public int fib(int n) {
        // bottom up approach 
        if(n <= 1) return n;
        int past = 0 , prev = 1;
        int ans = 0;

        for(int i = 2; i <= n; i++){
            ans = past + prev;
            past = prev;
            prev = ans;
        }
        return ans;
    }
}
// Tabulation : TC -> O(n) ; SP-> O(1) which is very optimized solution ...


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