class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int j=0;
        int maxLength = 0;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            while(set.contains(ch))
            {
                set.remove(s.charAt(j));
                j++;
            }
            set.add(s.charAt(i));
            maxLength = Math.max(maxLength, i-j+1);
        }
        return maxLength;
    }
}