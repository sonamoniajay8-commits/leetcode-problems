class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
             map.put(nums[i],i);
        }
        for(int[] num : operations){
            int id=map.get(num[0]);
            nums[id]=num[1];
            map.remove(num[0]);
            map.put(num[1],id);

        }
        return nums;

    }
}