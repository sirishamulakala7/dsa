class Solution {
    public String smallestPalindrome(String s) {
        int n = s.length();
        int half = n / 2;
        int[] count = new int[26];

        for (int i = 0; i < half; i++) {
            count[s.charAt(i) - 'a']++;
        }

        StringBuilder firstHalf = new StringBuilder(half);
        for (int i = 0; i < 26; i++) {
            while (count[i]-- > 0) {
                firstHalf.append((char) ('a' + i));
            }
        }

        StringBuilder result = new StringBuilder(n);
        result.append(firstHalf);
        if (n % 2 == 1) {
            result.append(s.charAt(half));
        }
        result.append(firstHalf.reverse());

        return result.toString();
    }
}