class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();

        int zero = 0;
        int one = 0;  

        for (int k = 0; k < t.length(); k++) {

            int oldZero = zero;
            int oldOne = one;

            
            if (oldZero < n && s.charAt(oldZero) == t.charAt(k)) {
                zero = oldZero + 1;
            }

         
            one = oldOne;

            if (oldOne < n && s.charAt(oldOne) == t.charAt(k)) {
                one = Math.max(one, oldOne + 1);
            }

            if (oldZero < n) {
                one = Math.max(one, oldZero + 1);
            }
        }

        return one == n;
    }
}