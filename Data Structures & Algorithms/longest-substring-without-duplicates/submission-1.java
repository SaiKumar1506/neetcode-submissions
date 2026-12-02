class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> se=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(se.contains(ch)){
                break;
            }
            se.add(ch);
        } 
        int maxLen=se.size();
        int left=0;
        for(int i=se.size();i<s.length();i++){
            while(se.contains(s.charAt(i))){
                se.remove(s.charAt(left));
                left++;
            }
            se.add(s.charAt(i));
            int len=i-left+1;
            maxLen=Math.max(len,maxLen);
        }
        return maxLen;
    }
}
