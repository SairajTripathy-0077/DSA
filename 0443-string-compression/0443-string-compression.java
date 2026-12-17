class Solution {
    public int compress(char[] c) {
        int n = c.length;
        int l = 0;
        int write=0;
        while(l<n){
            char current = c[l];
            int r = l;
            while(r<n && c[r]==current){
                r++;
            }
            int freq = r-l;
            c[write++] = current;
            if(freq > 1){
                for(char digit: String.valueOf(freq).toCharArray()){
                    c[write++] = digit;
                }
            }
            l=r;
        }
        return write;
    }
}
//"a","a","b","b","c","c","c"
//aabbccc