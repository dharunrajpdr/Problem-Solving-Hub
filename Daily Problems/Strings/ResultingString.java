class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char c : s.toCharArray()) {
            int len = st.length();
            if (len > 0) {
                char top = st.charAt(len - 1);
                if (helperAdjacent(top, c)) {
                    st.deleteCharAt(len - 1); // remove the top of the st
                    continue;
                }
            }
            st.append(c);
        }

        return st.toString();
    }

    private boolean helperAdjacent(char a, char b) {
        int difference = Math.abs(a - b);
        return difference == 1 || difference == 25; // e.g., 'a' and 'b' or 'z' and 'a'
    }
}
