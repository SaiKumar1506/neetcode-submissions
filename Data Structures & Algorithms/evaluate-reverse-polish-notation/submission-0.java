class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String str=tokens[i];
            if(str.equals("+") && !st.isEmpty()){
                int num2=Integer.parseInt(st.pop());
                int num1=Integer.parseInt(st.pop());
                int num3=num1+num2;
                st.push(Integer.toString(num3));
            }else if(str.equals("-") && !st.isEmpty()){
                int num2=Integer.parseInt(st.pop());
                int num1=Integer.parseInt(st.pop());
                int num3=num1-num2;
                st.push(Integer.toString(num3));

            }else if(str.equals("*") && !st.isEmpty()){
                int num2=Integer.parseInt(st.pop());
                int num1=Integer.parseInt(st.pop());
                int num3=num1*num2;
                st.push(Integer.toString(num3));

            }else if(str.equals("/") && !st.isEmpty()){
                int num2=Integer.parseInt(st.pop());
                int num1=Integer.parseInt(st.pop());
                int num3=num1/num2;
                st.push(Integer.toString(num3));

            }else{
                st.push(str);
            }
        }
        return Integer.parseInt(st.pop());
    }
}
