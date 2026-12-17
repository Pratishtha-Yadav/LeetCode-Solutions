import java.util.Arrays;

class Solution {
    public int longestCommonSubsequence(String text1, String text2) {

        if (text1.length() < text2.length()) {
            String t = text1;
            text1 = text2;
            text2 = t;
        }

        char[] a = text1.toCharArray();
        char[] b = text2.toCharArray();

        int[] prev = new int[b.length + 1];
        int[] curr = new int[b.length + 1];

        for (int i = 1; i <= a.length; i++) {
            for (int j = 1; j <= b.length; j++) {
                if (a[i - 1] == b[j - 1]) {
                    curr[j] = prev[j - 1] + 1;
                } else {
                    curr[j] = prev[j] > curr[j - 1] ? prev[j] : curr[j - 1];
                }
            }

            int[] temp = prev;
            prev = curr;
            curr = temp;
            Arrays.fill(curr, 0);
        }

        return prev[b.length];
    }
}