class Solution {
    public int minDeletion(String s, int k) {
        int[] freqChar = new int[26];
        for(char c:s.toCharArray()){
            freqChar[c-'a']++;
        }
        Arrays.sort(freqChar);
        int totalKeptChars = 0;
        for(int i=25;i>=0;i--){
            if(k==0){
                break;
            }
            if(freqChar[i]!=0){
                totalKeptChars+=freqChar[i];
                k--;
            }
        }
        int totalLength = s.length();
        return totalLength - totalKeptChars;
    }
}
