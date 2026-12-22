class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        int dist=0;
        for(int count:freq){
            if(count>0){
                dist++;
            }
        }
        int d=dist-k;
        if(d<=0){
            return 0;
        }
        Arrays.sort(freq);
        int dele=0;
        for(int count:freq){
            if(count>0){
                dele+=count;
                d--;
                if(d==0){
                    break;
                }
            }
        }
        return dele;

    }
}