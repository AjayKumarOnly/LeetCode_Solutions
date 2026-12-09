class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        backTracking(res,temp,visited,nums);
        return res;
    }
    private void backTracking(List<List<Integer>> res,List<Integer> temp, boolean[] visited  , int[] nums){
        if(temp.size() == nums.length){
            res.add(new ArrayList<>(temp));
            return ;
        }
        for(int i = 0; i < nums.length ; i++){
            if(visited[i]) continue;
            if(i > 0 && nums[i] == nums[i-1] && !visited[i - 1]) continue;
            temp.add(nums[i]);
            visited[i] = true;
            backTracking(res,temp,visited,nums);
            visited[i] = false;
            temp.remove(temp.size()-1);
        }
    }
}