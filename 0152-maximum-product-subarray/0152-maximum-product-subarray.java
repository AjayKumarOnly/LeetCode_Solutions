class Solution {
    public int maxProduct(int[] nums) {
        int maxProd = nums[0];
        int prefix = 1 , suffix = 1;

        for(int i = 0; i < nums.length ; i++){
             prefix = (prefix == 0 ? 1 : prefix) * nums[i];
             suffix = (suffix == 0 ? 1 : suffix) * nums[nums.length-1-i];
            maxProd = Math.max(maxProd,Math.max(prefix,suffix));
        } 
        return maxProd;
    }
}