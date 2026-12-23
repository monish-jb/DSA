
class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        char[] a = s.toCharArray();
        while(i < j) {
            while(i < j && !Character.isLetterOrDigit(a[i])) {
                i++;
            }
            while(i < j && !Character.isLetterOrDigit(a[j])) {
                j--;
            }
            char c = Character.toLowerCase(a[i]);
            char d = Character.toLowerCase(a[j]);
            if(c != d) return false;
            i++;
            j--;
        }

        return true;
    }
}
