public class onefourfivesix {
    static class Solution {
        public int maxVowels(String s, int k) {
            int count = 0;
            int maxCount = 0;

            // Count vowels in the first window
            for (int i = 0; i < k; i++) {
                char ch = s.charAt(i);
                if (isVowel(ch)) {
                    count++;
                }
            }
            maxCount = count;

            // Sliding window
            for (int i = k; i < s.length(); i++) {
                char outChar = s.charAt(i - k);
                char inChar = s.charAt(i);

                if (isVowel(outChar)) {
                    count--;
                }
                if (isVowel(inChar)) {
                    count++;
                }

                maxCount = Math.max(maxCount, count);
            }
            return maxCount;
        }

        private boolean isVowel(char ch) {
            return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        String s = "abciiidef";
        int k = 3;

        int result = sol.maxVowels(s, k);
        System.out.println("Maximum number of vowels in a substring of length " + k + ": " + result);
    }
}
