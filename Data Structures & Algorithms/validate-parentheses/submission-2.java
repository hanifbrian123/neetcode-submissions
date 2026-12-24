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
            
            if (stack.isEmpty()) return false;
            if (ch != mp.get(stack.peek())) return false;

            stack.pop();
        }
        return stack.isEmpty();
    }
}
