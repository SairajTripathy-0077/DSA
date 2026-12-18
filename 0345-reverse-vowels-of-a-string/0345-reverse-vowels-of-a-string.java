class Solution {
    public String reverseVowels(String s) {
        char[] word = s.toCharArray();
        int m = 0;
        int n = s.length()-1;
        String vowels = "aeiouAEIOU";
        while(m<n){
            while(m<n && vowels.indexOf(word[m])==-1){
                m++;
            }
            while(m<n && vowels.indexOf(word[n])==-1){
                n--;
            }
            char temp = word[m];
            word[m] = word[n];
            word[n] = temp;

            m++;
            n--;
        }
        String answer = new String(word);
        return answer;
    }
}