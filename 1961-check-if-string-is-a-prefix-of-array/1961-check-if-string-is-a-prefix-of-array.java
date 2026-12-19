class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String prefix[] = new String[words.length];
        int idx = 0;
        StringBuilder temp = new StringBuilder();
        for(String str : words){
            temp.append(str);
            prefix[idx++] = temp.toString();
        } 
        for(String str : prefix){
            if(str.equals(s)) return true;
        }
        return false;
    }
}