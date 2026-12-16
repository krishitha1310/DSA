class Solution {
    public String decodeMessage(String key, String message) {
        char[] map = new char[26];
        char next = 'a';

        for (int i = 0; i < key.length(); i++) {
            char ch = key.charAt(i);

            if (ch != ' ' && map[ch - 'a'] == '\u0000') {
                map[ch - 'a'] = next;
                next++;
            }
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < message.length(); i++) {
            char ch = message.charAt(i);

            if (ch == ' ') {
                ans.append(' ');
            } else {
                ans.append(map[ch - 'a']);
            }
        }

        return ans.toString();
    }
}