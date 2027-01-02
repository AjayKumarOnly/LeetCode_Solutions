class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> stack = new Stack<>() ;

        for(char c : num.toCharArray()){
            int n = c - '0';
            

            while(!stack.isEmpty() && k > 0 && stack.peek() > n  ){
                stack.pop();
                k--;
            }
            stack.push(n);
        }
        // if it is the ascending oder like 12345
        while(k-- > 0 && !stack.isEmpty()){
                stack.pop();
            }
        StringBuilder res = new StringBuilder();
        for(int i : stack){
            if(res.length() == 0 && i == 0) continue;
            res.append(i);
        }
        if(res.length() == 0) return "0";
        return res.toString();
    }
}