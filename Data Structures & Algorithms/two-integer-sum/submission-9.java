class Solution {
    public int[] twoSum(int[] nums, int target) {
        if(nums.length < 2) {
            return new int[]{-1,-1};
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        for(int i=0;i<nums.length;i++) {
            sum = nums[i];
            int res = target - sum;
            if(map.containsKey(res)) {
                return new int[]{map.get(res), i};
            }
            map.put(nums[i], i);
        }

        return new int[]{-1,-1};
    }
}
