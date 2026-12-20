class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : word.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        int score = 0;
        for (int i = 0; i < chars.length(); i++) {
            char c = chars.charAt(i);
            int available = freq.getOrDefault(c, 0);
            if (available > 0) {
                int points = Math.min(available, limits[i]);
                score += points;
                freq.put(c, available - points);
            }
        }
        return score;
    }
}