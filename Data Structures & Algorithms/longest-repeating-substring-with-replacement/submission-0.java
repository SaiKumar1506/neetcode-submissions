class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq=new int[26];
        int maxLen=0;
        int ans=0;
        int l=0;
        for(int r=0;r<s.length();r++){
            freq[s.charAt(r)-'A']++;
            maxLen=Math.max(freq[s.charAt(r)-'A'],maxLen);
            while((r-l+1)-maxLen>k){
                freq[s.charAt(l)-'A']--;
                l++;
            }
            ans=Math.max(r-l+1,ans);

        }
        return ans;
    }
}
