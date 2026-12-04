class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int gasSum = 0 , costSum = 0;

        for(int i = 0; i < gas.length ; i++){
            gasSum += gas[i];
            costSum += cost[i];
        }
        if(gasSum < costSum) return -1;
        
        int startIndex = 0 , totalSum = 0;
        for(int i = 0; i < gas.length ; i++){
           totalSum += gas[i] - cost[i];
           if(totalSum < 0){
                totalSum = 0;
                startIndex = i+1;
           }
        }
        return startIndex;
    }
}