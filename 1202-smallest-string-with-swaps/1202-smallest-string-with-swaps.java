class Solution {
    int[] par;

    int find(int x) {
        if (par[x] != x)
            par[x] = find(par[x]);
        return par[x];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        par = new int[n];

        for (int i = 0; i < n; i++)
            par[i] = i;

        for (List<Integer> p : pairs)
            par[find(p.get(0))] = find(p.get(1));

        HashMap<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++)
            map.computeIfAbsent(find(i), k -> new PriorityQueue<>()).add(s.charAt(i));

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++)
            ans.append(map.get(find(i)).poll());

        return ans.toString();
    }
}