class Solution {
    public int countPrefixes(String[] words, String s) {
        StringBuilder sb = new StringBuilder();
        int cnt = 0;
        Map<String,Integer> map = new HashMap<>();
        for(String str : words){
            map.put(str,map.getOrDefault(str,0)+1);
        }
        int ind = 0;
        String prefix[] = new String[s.length()];
        for(char c : s.toCharArray()){
            sb.append(Character.toString(c));
            prefix[ind++] = sb.toString();
        }
        for(String str : prefix){
            if(map.containsKey(str)){
                cnt += map.get(str);
            }
        }
        return cnt;
    }
}