class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n = shifts.length;
        shifts[n - 1] %= 26;
        for (int i = n - 2; i >= 0; i--) {
            shifts[i] = (shifts[i] % 26 + shifts[i + 1]) % 26;
        }

        char[] chars = s.toCharArray();
        for (int i = 0; i < n; i++) {
            chars[i] = (char) ('a' + (chars[i] - 'a' + shifts[i]) % 26);
        }

        return new String(chars);
    }
}
