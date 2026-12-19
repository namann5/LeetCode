class Solution {
    public int fillCups(int[] amount) {

        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        for(int x : amount) {
            if(x > 0) pq.add(x);
        }

        int time = 0;

        while(pq.size() >= 2) {

            int a = pq.poll();
            int b = pq.poll();

            a--;
            b--;

            if(a > 0) pq.add(a);
            if(b > 0) pq.add(b);

            time++;
        }

        if(!pq.isEmpty()) {
            time += pq.poll();
        }

        return time;
    }
}