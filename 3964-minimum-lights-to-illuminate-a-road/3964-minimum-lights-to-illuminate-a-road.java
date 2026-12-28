class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        List<int[]> intervals = new ArrayList<>();

        for(int i = 0; i < n; i++){
            if(lights[i] > 0){
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n -1, i + lights[i]);
                intervals.add(new int[]{l , r});
            }
        }

        intervals.sort((a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();

        for(int[] cur : intervals){
            if(merged.isEmpty()|| cur[0] > merged.get(merged.size() - 1)[1] + 1){
                merged.add(cur);
            } else {
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], cur[1]);
            }
        }

        int ans = 0;
        int prevEnd = -1;

        for(int[] seg : merged){
            int gapStart = prevEnd + 1;
            int gapEnd = seg[0] - 1;


            if(gapStart <= gapEnd){
                int len = gapEnd - gapStart + 1;
                ans += (len + 2)/3;
            }

            prevEnd = seg[1];
        }

        if(prevEnd < n - 1){
            int len = n - 1- prevEnd;
            ans += (len + 2) / 3;
        }

        return ans;
    }
}