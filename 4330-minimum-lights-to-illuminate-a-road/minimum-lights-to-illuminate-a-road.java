class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] diff=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int left=Math.max(0,i-lights[i]);
                int right=Math.min(n-1,i+lights[i]);
                diff[left]++;
                diff[right+1]--;
            }
        }

        int[] ill=new int[n];
        int run=0;
        for(int i=0;i<n;i++){
            run+=diff[i];
            ill[i]=run;
        }
        int add=0;
        int i=0;
        while(i<n){
            if(ill[i]>0){
                i++;
            }
            else{
                add++;
                i+=3;
            }
        }
        return add;
    }
}