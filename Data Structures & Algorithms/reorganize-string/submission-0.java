/*
a x y y
x y a y

y: 2
a: 1
x: 1
a x y

b a c b d c d

a
b: 2
c: 2
d: 2

a b c d b c d

a b c d a a
a b a c a d


a b a b a a

a b c d b c d


a  b  b  c  c  d  d  b  b

a: 1
b: 1
c: 1
d: 1

b  c  b  d  b  a  b  c  d



*/


class Solution {
    public String reorganizeString(String s) {
        var counts = new HashMap<Character, Integer>();
        var n = s.length();
        for (int i=0; i<n; i++) {
            Character c = s.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        var maxHeap = new PriorityQueue<Map.Entry<Character, Integer>>(
            (a, b) -> b.getValue() - a.getValue()
        );
        for (var entries: counts.entrySet()) {
            maxHeap.offer(entries);
        }

        StringBuilder sb = new StringBuilder();
        for (int i=0; i<n; i++) {
            if (sb.length() == 0 || maxHeap.peek().getKey() != sb.charAt(sb.length()-1)) {
                var peek = maxHeap.poll();
                sb.append(peek.getKey());
                peek.setValue(peek.getValue()-1);
                if (peek.getValue() > 0) maxHeap.offer(peek);
            } else if (maxHeap.size() >= 2) {
                var peek1 = maxHeap.poll();
                var peek2 = maxHeap.poll();
                sb.append(peek2.getKey());
                peek2.setValue(peek2.getValue()-1);
                if (peek2.getValue() > 0) maxHeap.offer(peek2);
                maxHeap.offer(peek1);
            } else {
                return "";
            }
        }
        return sb.toString();

    }
}

/*

a  b  b  c  c  d  d  b  b
a: 1
b: 4
c: 2
d: 2


*/ 