class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        if(n > m) return false;

        int[] arr = new int[26];
        int[] win = new int[26];

        for(int i = 0; i < n; i++) {
            arr[s1.charAt(i) - 'a']++;
            win[s2.charAt(i) - 'a']++;
        }

        for(int i = 0; i <= m - n; i++) {
            if(Arrays.equals(arr, win)) {
                return true;
            }

            else if(i + n < m) {
                win[s2.charAt(i) - 'a']--;
                win[s2.charAt(i + n) - 'a']++;
            }
        }

        return false;
    }
}