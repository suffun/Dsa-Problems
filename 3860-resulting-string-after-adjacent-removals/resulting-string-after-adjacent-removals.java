class Solution {
    public String resultingString(String s) {
    Stack<Character> st = new Stack<>();

    for(char ch : s.toCharArray()){
        if(!st.isEmpty()){
            char top = st.peek();
            if(Math.abs(ch - top) ==1 || Math.abs(ch - top)== 25){
                st.pop();
                continue;
            }
        }
        st.push(ch);
    }
    StringBuilder sb = new StringBuilder();
    for(char ch : st){
        sb.append(ch);
    }
    return sb.toString();

    }
}