class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        int id=0;
        long sum2=0;
        long ans=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            sum2+=nums[i];
            long r=sum-sum2;
            long left=sum2/(i+1);
            long right=(i==nums.length-1)?0:r/(nums.length-i-1);
            long d=Math.abs(left-right);
            if(d<ans){
                ans=d;
                id=i;
            }

            
        }
        return id;
    }
}