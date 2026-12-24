class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> mp = Map.of(
            '(',')',
            '{','}',
            '[',']'
        );

        for (char ch: s.toCharArray()) {
            if (mp.containsKey(ch)) { // open brackets
                stack.push(ch);
                continue;
            }

            if (ch == mp.get(stack.peek())) {
                stack.pop();
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }
}
