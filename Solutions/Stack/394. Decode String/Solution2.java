class Solution2{
    public String decodeString(String s) {
        return recursiveDecode(s.toCharArray());
    }

    private int i = 0;

    private String recursiveDecode(char[] s) {

        StringBuilder sb = new StringBuilder();
        int k = 0;
        while (i < s.length) {
            char c = s[i];
            i++;
            if (Character.isLetter(c)) {
                sb.append(c);
            } else if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');
            } else if (c == '[') {
                String t = recursiveDecode(s);
                sb.repeat(t, k);
                k = 0;
            } else {
                break;
            }
        }
        return sb.toString();
    }
}