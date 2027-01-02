class Solution {
    public int secondHighest(String s) {
        int first = -1 , second = -1;
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                if(first < Character.getNumericValue(c)){
                    second = first;
                    first = Character.getNumericValue(c);
                }
                else if (Character.getNumericValue(c) < first && Character.getNumericValue(c) > second){
                    second = Character.getNumericValue(c);
                }
            }
        }
        return second;
    }
}