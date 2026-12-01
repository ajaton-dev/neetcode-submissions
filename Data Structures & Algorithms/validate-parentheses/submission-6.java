
class Solution {
    public boolean isValid(String s) {
        char[] charArr = s.toCharArray();
        Deque<String> stack = new ArrayDeque<>();

        for(char c : charArr){
            switch (c) {
                case '(' : 
                    stack.push("(");
                    break;
                case '{' : 
                    stack.push("{");
                    break;
                case '[' : 
                    stack.push("[");
                    break;
                case ')' : 
                    System.out.println("Top element: " + stack.peek());
                    if(stack.isEmpty() || stack.pop() != "("){
                        return false;
                    }
                    break;
                case ']' : 
                    System.out.println("Top element: " + stack.peek());
                    if(stack.isEmpty() || stack.pop() != "["){
                        return false;
                    }
                    break;
                case '}' : 
                    System.out.println("Top element:" + stack.peek());
                    if(stack.isEmpty() || stack.pop() != "{"){
                        return false;
                    }
                    break;
                default : 
                break;
            }
            
        }
        return stack.isEmpty();
    }
}
