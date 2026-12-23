class Solution {
    public int pivotIndex(int[] nums) {
    //     int arr1[]=new int[nums.length];
    //     int arr2[]=new int[nums.length];
    //     for(int i=1;i<arr1.length;i++){
    //         arr1[i]=arr1[i-1]+nums[i-1];
    //     }

    //     for(int i=arr1.length-2;i>=0;i--){
    //         arr2[i]=arr2[i+1]+nums[i+1];
    //     }
    // int ans=-1;
    //     for(int i=0;i<arr1.length;i++){
    //         if(arr1[i]==arr2[i]){
    //             ans=i;
    //             break;
    //         }
    //     }
    //     return ans;
    int sum=0;
    for(int i=0;i<nums.length;i++){
        sum+=nums[i];
    }
    int prev=0;
    for(int i=0;i<nums.length;i++){
        sum-=nums[i];
        if(prev==sum){
            return i;
        }
        prev+=nums[i];
    }
    return -1;




    }
}