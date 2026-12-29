class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int left = 0;
        int right = n - 1;
        char[] chars = s.toCharArray();
        while (left <= right) {
            char a = chars[left];
            char b = chars[right];
            if (!isAlphaNumeric(a)) {
                left++;
                continue;
            }
            if (!isAlphaNumeric(b)) {
                right--;
                continue;
            }
            if (Character.toLowerCase(a) != Character.toLowerCase(b)) return false;
            left++;
            right--;
        }
        return true;
    }

    public boolean isAlphaNumeric(char c) {
        return ('A' <= c && c <= 'Z') || ('a' <= c && c <= 'z')
            || ('0' <= c && c <= '9');
    }
}
