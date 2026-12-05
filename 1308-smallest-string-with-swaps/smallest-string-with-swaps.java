class Solution {

    class UF{
        int[] parents;
        int[] rank;

        public UF(int n){
            this.parents = new int[n];
            this.rank = new int[n];
            for(int i = 0; i < n; i++){
                parents[i] = i;
                rank[i] = 1;
            }
        }

        public int find(int node){
            int curr = node;
            while(curr != parents[curr]){
                parents[curr] = parents[parents[curr]];
                curr = parents[curr];
            }
            return curr;
        }

        public void union(int n1, int n2){
            int pn1 = find(n1), pn2 = find(n2);
            if(pn1 == pn2) return;
            if(rank[pn2] > rank[pn1]){
                int temp = pn1;
                pn1 = pn2;
                pn2 = temp;
            }
            parents[pn2] = pn1;
            rank[pn1] += rank[pn2];
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        if(pairs.size() == 0) return s;

        int n = s.length();
        UF dsu = new UF(n);
        for(List<Integer> pair : pairs){
            dsu.union(pair.get(0), pair.get(1));
        }
        Map<Integer, PriorityQueue<Character>> components = new HashMap<>();
        for(int i = 0; i < n; i++){
            int parent = dsu.find(i);
            components.computeIfAbsent(parent, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            int parent = dsu.find(i);
            sb.append(components.get(parent).poll());
        }
        return sb.toString();
    }
}