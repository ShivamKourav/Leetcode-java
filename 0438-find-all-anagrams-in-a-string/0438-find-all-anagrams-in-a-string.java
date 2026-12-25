class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int m = s.length();
        int n = p.length();

        int[] freq = new int[26];
        int[] freq1 = new int[26];

        if(m < n) return new ArrayList<>();

        for(int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
            freq1[p.charAt(i) - 'a']++;
        }

        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i <= m - n; i++) {
            if(Arrays.equals(freq, freq1)) {
                ans.add(i);
            }

            if(i < m - n) {
                freq[s.charAt(i) - 'a']--;
                freq[s.charAt(i + n) - 'a']++;
            }
        }

        return ans;
    }
}