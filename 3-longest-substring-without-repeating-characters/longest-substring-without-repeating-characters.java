class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer>seen= new HashMap<>();
        int left=0;
        int maxlen=0;
        for(int right=0;right<s.length();right++){
            char current=s.charAt(right);
            if (seen.containsKey(current) && seen.get(current)>=left){
                left=seen.get(current)+1;
            }
            seen.put(current,right);
            maxlen=Math.max(maxlen,right-left+1);
        }return maxlen;
    }
}