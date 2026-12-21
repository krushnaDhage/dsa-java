// class Solution {
//     public boolean isPalindrome(String s) {
//         s = s.toLowerCase();
//         int right = s.length() - 1;
//         int left=0;
//         while (left < right) {
//             if (!Character.isLetterOrDigit(s.charAt(left))) {
//                 left++;
//                 continue;
//             }
//             if (!Character.isLetterOrDigit(s.charAt(right))) {
//                 right--;
//                 continue;
//             }
//             if (s.charAt(left) != s.charAt(right)) {
//                 return false;
//             }
//             left++;
//             right--;

//         }
//         return true;
//     }
// }
class Solution
{
    boolean check(String s,int l,int r)
    {
        if(l>=r)
        {
            return true;
        }
         if (!Character.isLetterOrDigit(s.charAt(l))) {
            l++;
           return check(s,l,r);
         }
          if (!Character.isLetterOrDigit(s.charAt(r))) {
                r--;
                return check(s,l,r);
            }
             if (s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;

            return check(s,l,r);
    }
  public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        return check(s, 0, s.length() - 1);
    }
}