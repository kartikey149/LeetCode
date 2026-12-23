class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        int i=0;
        int j=0;
        int ans=Integer.MIN_VALUE;
        Map<Integer,Integer> map=new HashMap<>();
        while(i<nums.length){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
                while(j<nums.length && map.get(nums[i])>k){
                    map.put(nums[j],map.getOrDefault(nums[j],0)-1);
                    j++;
                }
                ans=Math.max(i-j+1,ans);
                i++;
        }
        return ans;
    }
}