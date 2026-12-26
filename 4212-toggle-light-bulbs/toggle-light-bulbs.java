class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] b=new boolean[101];
        for(int num:bulbs){
            b[num]=!b[num];
        }
        List<Integer> list=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(b[i]){
                list.add(i);
            }
        }
        return list;

    }
}