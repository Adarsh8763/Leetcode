class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        PriorityQueue<Object[]> pq = new PriorityQueue<>((a,b) -> (int)b[1]-(int)a[1]);
        StringBuilder sb = new StringBuilder();

        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        for(char key : map.keySet()){
            pq.offer(new Object[]{key, map.get(key)});
        }
        while(!pq.isEmpty()){
            Object[] pairs = pq.poll();
            char ch = (char)pairs[0];
            int freq = (int)pairs[1];

            for(int i=0; i<freq; i++){
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}