class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n,3);
        if(presses == 0) return 1;
        if(presses == 1){
            if(n == 1) return 2;
            else if(n == 2) return 3;
            else return 4;
        }
        else if( presses == 2){
            if(n == 1) return 2;
            else if(n == 2) return 4;
            else return 7;
        }
        return n == 1 ? 2 : n == 2 ? 4 : 8;
    }
}