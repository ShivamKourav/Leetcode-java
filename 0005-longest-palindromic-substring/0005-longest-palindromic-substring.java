class Solution {
    public String longestPalindrome(String s) {
        String ans = "";
        for(int i = 0; i < s.length(); i++) {
            int left = i;
            int right = i + 1;
            while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                String str = s.substring(left, right + 1);
                if(str.length() > ans.length()) {
                    ans = str;
                }
                left--;
                right++;
            }
            left = i;
            right = i;
            while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                String str = s.substring(left, right + 1);
                if(str.length() > ans.length()) {
                    ans = str;
                }
                left--;
                right++;
            }
        }
        return ans;
    }
}