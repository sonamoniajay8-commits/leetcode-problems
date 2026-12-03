class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] itemGroup = Arrays.copyOf(group, n);
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (itemGroup[i] == -1) {
                itemGroup[i] = nextGroupId++;
            }
        }
        int totalGroups = nextGroupId;

        List<List<Integer>> groupGraph = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new ArrayList<>());
        }
        int[] groupInDegree = new int[totalGroups];

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        List<List<Integer>> groupItems = new ArrayList<>(totalGroups);
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int g = 0; g < totalGroups; g++) {
            groupItems.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            groupItems.get(itemGroup[i]).add(i);
        }

        int[] itemInDegree = new int[n];
        Set<Long> seenGroupEdges = new HashSet<>();

        for (int v = 0; v < n; v++) {
            int gV = itemGroup[v];
            for (int u : beforeItems.get(v)) {
                int gU = itemGroup[u];
                if (gU == gV) {
                    itemGraph.get(u).add(v);
                    itemInDegree[v]++;
                } else {
                    long edgeKey = (((long) gU) << 32) | (gV & 0xffffffffL);
                    if (seenGroupEdges.add(edgeKey)) {
                        groupGraph.get(gU).add(gV);
                        groupInDegree[gV]++;
                    }
                }
            }
        }

        List<Integer> sortedGroups = topoSortGroups(groupGraph, groupInDegree, totalGroups);
        if (sortedGroups.size() < totalGroups) {
            return new int[0];
        }

        int[] result = new int[n];
        int idx = 0;

        for (int g : sortedGroups) {
            List<Integer> members = groupItems.get(g);
            if (members.isEmpty()) {
                continue;
            }
            List<Integer> sortedMembers = topoSortGroupItems(members, itemGraph, itemInDegree);
            if (sortedMembers.size() < members.size()) {
                return new int[0];
            }
            for (int item : sortedMembers) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSortGroups(List<List<Integer>> adj, int[] inDegree, int numNodes) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numNodes; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(numNodes);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : adj.get(curr)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }

    private List<Integer> topoSortGroupItems(
            List<Integer> members,
            List<List<Integer>> itemGraph,
            int[] itemInDegree
    ) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int item : members) {
            if (itemInDegree[item] == 0) {
                queue.offer(item);
            }
        }

        List<Integer> order = new ArrayList<>(members.size());
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : itemGraph.get(curr)) {
                if (--itemInDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}