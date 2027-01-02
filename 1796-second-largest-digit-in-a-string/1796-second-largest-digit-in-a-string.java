class Solution {
    public int secondHighest(String s) {
        int max = -1, sec = -1;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int d = c - '0';

                if (d > max) {
                    sec = max;
                    max = d;
                } 
                else if (d < max && d > sec) {
                    sec = d;
                }
            }
        }

        return sec;
    }
}