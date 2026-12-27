class Solution {
    public int dominantIndex(int[] nums) {
        int n=nums.length;
        int m1=-1;
        int m2=-1;
        int idx=-1;

        for(int i=0;i<n;i++){
            int num=nums[i];
            if(num>m1){
                m2=m1;
                m1=num;
                idx=i;
            }
            else if(num>m2){
                m2=num;
            }
        }
        return m1>=2*m2?idx:-1;
        
    }
}