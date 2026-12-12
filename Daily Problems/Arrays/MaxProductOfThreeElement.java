class Solution {
    public long maxProduct(int[] nums) {
        int n =nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]<0){
                nums[i]=-nums[i];
            }
        }
        Arrays.sort(nums);
        long l =nums[n-1];
        long sl=nums[n-2];

        return l*sl*100000L;
    }
}
