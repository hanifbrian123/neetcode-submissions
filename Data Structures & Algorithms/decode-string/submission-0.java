class Solution {
    public String decodeString(String s) {
        StringBuilder ans = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            if (Character.isDigit(s.charAt(i))) {
                int times = s.charAt(i) - '0'; i += 2;
                StringBuilder sub = new StringBuilder();
                int countOpen = 1;
                while (true) {
                    if (s.charAt(i) == '[') {
                        countOpen++;
                    } else if (s.charAt(i) == ']') {
                        countOpen--;
                    }
                    if (countOpen == 0) break;
                    sub.append(s.charAt(i));
                    i++;
                }
                ans.append(
                    decodeString(sub.toString()).repeat(times)
                );
                i++;
            } else {
                ans.append(
                    s.charAt(i)
                );
                i++;
            }
        }
        return ans.toString();
    }
}

// 2[a3[b]]c

// 2[]
// a3[b]



// 2[abbb] + c
// ->a + bbb + a + 3[c]
// ->b