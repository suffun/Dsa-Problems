class Solution {
    public int maxPower(String s) {
        Stack<Character> st = new Stack<>();
        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (st.isEmpty() || st.peek() == ch) {
                st.push(ch);
            } else {
                max = Math.max(max, st.size());
                st.clear();
                st.push(ch);
            }
        }

        return Math.max(max, st.size());
    }
}