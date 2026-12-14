class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        int n1 , n2;
        for(String i : tokens){
            switch(i){
                case "+"->{
                    stack.push(stack.pop() + stack.pop());
                }
                case "-" ->{
                    n1  = stack.pop();
                    n2  = stack.pop();
                    stack.push(n2-n1);
                }
                case "*" ->{
                    stack.push(stack.pop() * stack.pop());
                }
                case "/" -> {
                    n1  = stack.pop();
                    n2  = stack.pop();
                    stack.push(n2/n1);
                }
                default ->{
                    stack.push(Integer.parseInt(i));
                }
            }
        }
        return stack.pop();
    }
}