class Solution {
    public String decryptMessage(String s) {
        StringBuilder res = new StringBuilder();
        for (String t : s.split(" ")) {
            int i = t.indexOf('#'), k = Integer.parseInt(t.substring(i + 1)) % 26;
            if (res.length() > 0) res.append(' ');
            for (int j = 0; j < i; j++) {
                res.append((char) ((t.charAt(j) - 'a' - k + 26) % 26 + 'a'));
            }
        }
        return res.toString();
    }
}