class Solution {
    public boolean isValid(String s) {
        Stack<Character> stk = new Stack<>();
        for(char c: s.toCharArray()){
            if(c==')' && !stk.empty() && stk.peek() == '('){
                stk.pop();
            }
            else if(c=='}' && !stk.empty() && stk.peek() == '{'){
                stk.pop();
            }
            else if(c==']' && !stk.empty() && stk.peek() == '['){
                stk.pop();
            }
            else if(c=='{'||c=='['||c=='('){
                stk.push(c);
            }else {
                return false;
            }
        }
        if(stk.empty()) return true;
        else return false;
    }
}