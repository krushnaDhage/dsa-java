class Solution {
    boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }

    public int maxVowels(String s, int k) {
       
        int count = 0;
        
        s = s.toLowerCase();
        int n = s.length();
        for (int i = 0; i < k; i++) {
            char ch = s.charAt(i);

            if (isVowel(ch)) {
                count++;
            }
        }
        int maxCount = count;
        for(int i=k;i<n;i++)
        {
            char ch1=s.charAt(i);
            if(isVowel(ch1))
            {
                count++;
            }
            char ch2=s.charAt(i-k);
            if(isVowel(ch2))
            {
                count--;
            }
            maxCount=Math.max(count,maxCount);
        }
        return maxCount;
        }
}