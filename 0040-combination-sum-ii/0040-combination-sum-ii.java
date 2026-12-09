class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        backTrack(0,res,temp,candidates,target);
        return res;
    }
    private void backTrack(int pos , List<List<Integer>> res, List<Integer> temp,int[] candidates, int target ){
        if(target < 0) return ;
        if(target == 0) {
            res.add(new ArrayList<>(temp));
        }
        for(int i = pos; i < candidates .length; i++){
            if (i > pos && candidates[i] == candidates[i - 1])
                continue;
            if (candidates[i] > target) {
                break;
            }
            temp.add(candidates[i]);
            backTrack(i+1,res,temp,candidates,target-candidates[i]);
            temp.remove(temp.size()-1);
        }
    }
}