class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if(n > m) return false;
        int j0 = 0, j1 = 0;
        for(int i = 0; i < m; i++){
            char c = t.charAt(i);
            if(j1 < n && s.charAt(j1) == c){
                j1++;
            }
            j1 = Math.max(j1, j0 + 1);
            if(j0 < n && s.charAt(j0) == c){
                j0++;
            }
            if(j1 == n) return true;
        }
        return false;
    }
}