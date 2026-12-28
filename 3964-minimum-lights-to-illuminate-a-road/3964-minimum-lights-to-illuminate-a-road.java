class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] visible = new int[n + 1];
        int res = 0;

        for(int i = 0; i < n; i++){
            int v = lights[i];
            if(v > 0){
                int leftRange = Math.max(0, i - v);
                int rightRange = Math.min(n - 1, i + v);

                visible[leftRange]++;
                visible[rightRange + 1]--;
            }
        }
        // Prefix sum
        for(int i = 1; i < n; i++){
            visible[i] += visible[i - 1];
        }
        // Greedy approach (unchanged)
        for(int i = 0; i < n; i++){
            if(visible[i] == 0){
                res++;
                i += 2;
            }
        }
        return res;
    }
}