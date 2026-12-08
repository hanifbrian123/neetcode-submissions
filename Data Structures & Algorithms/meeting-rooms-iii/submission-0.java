class Solution {
    public int mostBooked(int n, int[][] meetings) {
        ArrayList<Integer>[] rooms = new ArrayList[n];
        for (int i=0; i<n; i++) {
            rooms[i] = new ArrayList<>();
        }
        Arrays.sort(meetings, (a, b) -> a[0] - b[0]);

        for (var m: meetings) {
            // check is there is a room that end <= cur start
            int room = -1;
            for (int i=0; i<n; i++) {
                if (rooms[i].size() == 0 || rooms[i].get(rooms[i].size()-1) <= m[0]) {
                    room = i;
                    break;
                }
            }

            if (room == -1) {
                int minTime = Integer.MAX_VALUE;
                for (int i=0; i<n; i++) {
                    if (rooms[i].get(rooms[i].size()-1) < minTime) {
                        minTime = rooms[i].get(rooms[i].size()-1);
                        room = i;
                    }
                }
                int end = m[1] + (rooms[room].get(rooms[room].size()-1) - m[0]);
                rooms[room].add(end);
            } else {
                rooms[room].add(m[1]);
            }
        }

        // for (int i=0; i<n; i++) {
        //     System.out.println(rooms[i].toString());
        // }

        int res = 0;
        int maxHeld = 0;
        for (int i=0; i<n; i++) {
            var room = rooms[i];
            if (room.size() > maxHeld) {
                maxHeld = room.size();
                res = i;
            }
        }
        return res;


    }
}


/*
[[1,20],[2,10],[3,5],[4,9],[6,8]]



[20] [10] [5, 10]

[1] [] []

10^7
*/