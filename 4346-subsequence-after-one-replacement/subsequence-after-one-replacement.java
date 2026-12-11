class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();

        int state0 = 0;

        int state1 = -1;

        for (int j = 0; j < t.length(); j++) {

            char c = t.charAt(j);

            int next0 = state0;
            int next1 = state1;

            if (state0 < n && s.charAt(state0) == c) {
                next0 = state0 + 1;
            }

            if (state1 >= 0 && state1 < n
                    && s.charAt(state1) == c) {
                next1 = state1 + 1;
            }

            if (state0 < n) {
                next1 = Math.max(next1, state0 + 1);
            }

            state0 = next0;
            state1 = next1;

            if (state0 == n || state1 == n) {
                return true;
            }
        }

        return false;
    }
}