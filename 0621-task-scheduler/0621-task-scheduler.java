class Solution {
    public int leastInterval(char[] tasks, int n) {
        // Find Freq
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch : tasks){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        // Max freq track using PQ [freq, ExecutionTime]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0]-a[0]);
        // To maintain cooldown period
        Queue<int[]> q = new LinkedList<>();

        for(char key : map.keySet()){
            pq.offer(new int[]{map.get(key), 0});
        }

        int time = 0;
        while(!pq.isEmpty() || !q.isEmpty()){
            time++;
            if(!pq.isEmpty()){
                int[] pairsPQ = pq.poll();
                int freq = pairsPQ[0];
                int execTime = pairsPQ[1];
                freq--;
                if(freq != 0){
                    execTime = n + time;
                    q.offer(new int[]{freq, execTime});
                }
            }

            if(!q.isEmpty() && q.peek()[1] <= time){
                int[] pairsQ = q.poll();
                pq.offer(new int[]{pairsQ[0], pairsQ[1]});
            }
        }
        return time;
    }
}