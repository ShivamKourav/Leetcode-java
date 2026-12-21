class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()) return "";

        HashMap<Character, Integer> map1 = new HashMap<>();

        for(char ch : t.toCharArray()) {
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }

        int left = 0;
        int minlen = Integer.MAX_VALUE;
        int start = 0;
        int count = 0;

        for(int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if(map1.containsKey(ch)) {
                if(map1.get(ch) > 0) count++;

                map1.put(ch, map1.get(ch) - 1);
            }

            while(count == t.length()) {
                if(right - left + 1 < minlen) {
                    minlen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);

                if(map1.containsKey(leftChar)) {
                    map1.put(leftChar, map1.get(leftChar) + 1);

                    if(map1.get(leftChar) > 0) count--;
                }

                left++;
            }
        }

        if(minlen == Integer.MAX_VALUE) {
            return "";
        }
        else{
            return s.substring(start, start + minlen);
        }
    }
}