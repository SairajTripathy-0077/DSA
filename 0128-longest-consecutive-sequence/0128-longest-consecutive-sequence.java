class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num: nums){
            set.add(num);
        }
        int max = 0;
        int cnt = 0;
        for(int i : set){
            if(!set.contains(i-1)){
                int num = i;
                cnt = 1;
                while(set.contains(num+1)){
                    cnt++;
                    num++;
                }
                max = Math.max(max, cnt);
            }
        }
        return max;
    }
}