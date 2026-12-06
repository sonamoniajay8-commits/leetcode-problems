class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer,Deque<Integer>> g=new HashMap<>();
        Map<Integer,Integer> deg=new HashMap<>();
        for(int[] p:pairs){
            g.computeIfAbsent(p[0],k->new ArrayDeque<>()).addLast(p[1]);
            deg.put(p[0],deg.getOrDefault(p[0],0)+1);
            deg.put(p[1],deg.getOrDefault(p[1],0)-1);
        }
        int s=pairs[0][0];
        for(var e:deg.entrySet()){
            if(e.getValue()==1){s=e.getKey();break;}
        }
        List<int[]> res=new ArrayList<>();
        Deque<Integer> st=new ArrayDeque<>();
        st.push(s);
        while(!st.isEmpty()){
            int u=st.peek();
            Deque<Integer> q=g.get(u);
            if(q!=null&&!q.isEmpty()){
                st.push(q.pollFirst());
            }else{
                int v=st.pop();
                if(!st.isEmpty()){
                    res.add(new int[]{st.peek(),v});
                }
            }
        }
        Collections.reverse(res);
        return res.toArray(new int[0][]);
    }
}