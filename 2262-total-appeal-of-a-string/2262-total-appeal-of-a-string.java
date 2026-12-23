class Solution {
    public long appealSum(String s) {
        long ans = 0, cur = 0;
        int[] last = new int[26];

        Arrays.fill(last, -1);

        for(int i = 0; i < s.length(); i++){
            int x = s.charAt(i) - 'a';


            cur += i - last[x];
            ans += cur;

            last[x] = i;
        }

        return ans;
        
    }

    
}