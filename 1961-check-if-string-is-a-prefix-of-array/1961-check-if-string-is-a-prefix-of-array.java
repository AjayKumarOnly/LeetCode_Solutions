class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder res = new StringBuilder();
        for(String str : words){
            res.append(str);
            if(res.toString().equals(s)) return true;
        }
        return false;
    }
}