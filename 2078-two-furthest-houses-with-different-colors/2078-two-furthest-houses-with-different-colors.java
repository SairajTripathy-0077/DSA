class Solution {
    public int maxDistance(int[] colors) {
        int n = colors.length, dist=0;
        for(int i=0;i<n;i++){
            if(colors[i]!=colors[n-1]){
                dist = Math.max(n-1-i,dist);
            }
            if(colors[i]!=colors[0]){
                dist = Math.max(i,dist);
            }
        }
        return dist;
    }
}