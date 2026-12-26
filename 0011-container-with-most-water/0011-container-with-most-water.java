class Solution {
    public int maxArea(int[] height) {
        int n = height.length, res = 0;

        int left = 0 , right = n-1;
        while(left <= right ){
            int h = Math.min(height[left] , height[right]);
            int w = right - left;
            int area = h * w;
            if(res <= area) {
                res = area;
            }
            if(height[left] <= height[right]) left++;
            else right--;
        }
        return res;
    }
}