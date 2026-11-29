class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootU = uf.find(requests[i][0]);
            int rootV = uf.find(requests[i][1]);
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canMerge = true;
            for (int[] r : restrictions) {
                int rootX = uf.find(r[0]);
                int rootY = uf.find(r[1]);

                // Check if merging rootU and rootV would connect rootX and rootY
                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                uf.union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    private static class UnionFind {
        private final int[] parent;
        private final int[] size;

        UnionFind(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int rootA, int rootB) {
            if (rootA == rootB) return;
            if (size[rootA] < size[rootB]) {
                parent[rootA] = rootB;
                size[rootB] += size[rootA];
            } else {
                parent[rootB] = rootA;
                size[rootA] += size[rootB];
            }
        }
        
    }
}