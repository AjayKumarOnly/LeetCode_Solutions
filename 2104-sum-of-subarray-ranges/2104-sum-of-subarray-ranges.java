class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        int n = nums.length;
        int low = Integer.MAX_VALUE , high = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            low = nums[i];
            high = nums[i];
            for(int j=i;j<n;j++){
                low = Math.min(nums[j],low);
                high = Math.max(high,nums[j]);
                ans += high - low;
            }
        }
        return ans;
    }
}