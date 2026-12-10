class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        // Map<Integer,Integer> map=new HashMap<>();
        Map<Integer,Integer> map2=new HashMap<>();
        
        for(int i=0;i<nums.length;i++){
            map2.put(nums[i],i);
        }
        for(int[] j:op){
            int old=j[0];
            int neww=j[1];
            int i=map2.get(old);
            nums[i]=neww;
            map2.remove(old);
            map2.put(neww,i);


        }
        return nums;

    }
}