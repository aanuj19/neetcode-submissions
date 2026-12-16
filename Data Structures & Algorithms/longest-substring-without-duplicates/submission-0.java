class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> charSet = new HashSet<>();
        int i=0;
        int max = 0;
        for(int j=0; j<s.length(); j++){
            while(charSet.contains(s.charAt(j))){
                charSet.remove(s.charAt(i));
                i++;
            }
            charSet.add(s.charAt(j));
            max = Math.max(max, j-i+1);
        }
        return max;
    }
}
