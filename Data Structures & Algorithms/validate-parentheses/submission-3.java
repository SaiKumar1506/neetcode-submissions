class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch=='{' || ch=='[' || ch=='('){
                st.push(ch);
                continue;
            }
            if(!st.isEmpty() && st.peek()=='{' && ch=='}'){
                st.pop();
            }else if(!st.isEmpty() && st.peek()=='[' && ch==']'){
                st.pop();
            }else if(!st.isEmpty() && st.peek()=='(' && ch==')'){
                st.pop();
            }else{
                st.push(ch);
            }
        }
        return st.isEmpty();
    }
}
