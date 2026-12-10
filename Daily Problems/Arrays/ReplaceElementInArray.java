class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int[] op:operations){
            int oldVal = op[0];
            int newVal = op[1];

            int idx = map.get(oldVal);
            nums[idx] = newVal;

            map.remove(oldVal);
            map.put(newVal,idx);

        }
        return nums;
    }
}
