class Solution {
    public String licenseKeyFormatting(String s, int k) {
        StringBuilder clean = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c != '-') clean.append(Character.toUpperCase(c));
        }
        int n = clean.length();
        if (n == 0) return "";
        StringBuilder res = new StringBuilder();
        int first = n % k;
        if (first == 0) first = k;
        res.append(clean, 0, first); 
        for (int i = first; i < n; i += k) {
            res.append('-').append(clean, i, i + k);
        }
        return res.toString();
    }
}