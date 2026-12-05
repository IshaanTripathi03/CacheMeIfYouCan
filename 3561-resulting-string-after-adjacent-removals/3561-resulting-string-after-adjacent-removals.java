class Solution {
    public String resultingString(String s) {
        ArrayDeque<Character> st=new ArrayDeque<>();
        for(char ch:s.toCharArray()){
            if(!st.isEmpty() && ch=='a' && st.peek()=='z'){
                st.pop();
                continue;
            }
            if(!st.isEmpty() && ch=='z' && st.peek()=='a'){
                st.pop();
                continue;
            }
            if(!st.isEmpty() && Math.abs(ch-st.peek())==1){
                st.pop();
                continue;
            }
            st.push(ch);
        }
        StringBuilder result=new StringBuilder();
        while(!st.isEmpty()){
            result.append(st.pop());
        }
        return result.reverse().toString();
    }
}