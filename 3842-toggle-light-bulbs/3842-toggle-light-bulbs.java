class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for(int i=0;i<bulbs.size();i++){
            map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i),0)+1);
        }
        // System.out.println(map);
        for(Map.Entry<Integer,Integer> val : map.entrySet()){
            if(val.getValue() % 2 == 1)res.add(val.getKey());
        }
        Collections.sort(res);
        return res;
    }
}