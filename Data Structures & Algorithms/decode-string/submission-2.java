class Solution {
    private int i = 0;
    public String decodeString(String s) {
        return helper(s);
    }
    private String helper(String s) {
        StringBuilder res = new StringBuilder();
        int k = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');
            } else if (c == '[') {
                i++;
                res.append(helper(s).repeat(k));
                k = 0;
            } else if (c == ']') {
                return res.toString();
            } else {
                res.append(c);
            }
            i++;
        }
        return res.toString();
    }
}

// a24[a3[b]]c
// res = a + 24 * abbb + c
// k = 24

// res = abbb
// k = 3
// 2[]
// a3[b]



// 2[abbb] + c
// ->a + bbb + a + 3[c]
// ->b