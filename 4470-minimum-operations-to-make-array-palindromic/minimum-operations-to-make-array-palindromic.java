class Solution {
    public int minOperations(int[] nums) {
        Map<Integer,Integer> m=new HashMap<>();
        int o=0;
        for(int i=0;i<nums.length/2;i++){
            int a=nums[i];
            int b=nums[nums.length-1-i];
            if(a!=b){
                int a1=f(m,a);
                int b1=f(m,b);
                if(a1!=b1){
                    m.put(a1,b1);
                    o++;
                }
            }
        }
        return o;
    }
    static int f(Map<Integer,Integer> m,int k){
        m.putIfAbsent(k,k);
        if(m.get(k)!=k){
            m.put(k,f(m,m.get(k)));
        }
        return m.get(k);
    }
}