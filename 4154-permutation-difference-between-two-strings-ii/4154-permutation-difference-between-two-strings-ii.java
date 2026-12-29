class Solution {
    public long findPermutationDifference(String s, String t) {
        Map<Character,List<Integer>> map1 = new HashMap<>();
        Map<Character,List<Integer>> map2 = new HashMap<>();

        for(int i=0;i<s.length();i++){
           map1.computeIfAbsent(s.charAt(i), k -> new ArrayList<>()).add(i);
        }
        for(int i=0;i<t.length();i++){
           map2.computeIfAbsent(t.charAt(i), k -> new ArrayList<>()).add(i);

        }

        long cost = 0;

        for (char c : map1.keySet()) {
            List<Integer> m1 = map1.get(c);
            List<Integer> m2 = map2.get(c);
            
            for (int i = 0; i < m1.size(); i++) {
                cost += Math.abs(m1.get(i) - m2.get(i));
            }
        }
        return cost;
    }
}