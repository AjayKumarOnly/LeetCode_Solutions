class Solution {
    public long interchangeableRectangles(int[][] rec) {
        long sum = 0;
        Map<Double,Integer> map = new HashMap<>();
        for(int i=0;i<rec.length;i++){
            // map.put((double)rec[i][0]/rec[i][1],map.getOrDefault((double)rec[i][0]/rec[i][1],0)+1);
            double ratio = (double)rec[i][0]/rec[i][1];
            map.put(ratio,map.getOrDefault(ratio,0)+1);
        }
            
        for(Double key : map.keySet())
            sum+=(long)map.get(key)*(map.get(key)-1)/2;
        return sum;
    }
}