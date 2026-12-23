class Solution {
    public boolean isVowels(char ch) {
        return (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u');
    }

    public long countVowels(String s) {
        int n = s.length();
        long count = 0;

        for (int i = 0; i < n; i++) {
            if (isVowels(s.charAt(i))) {
                count += (long) (i + 1) * (n - i);
            }
        }
        return count;
    }
}

//(i + 1) * (n - i) formula for calculating substring mtlb word kitne substring me aaya h