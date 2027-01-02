class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Set<List<Integer>> set = new HashSet<>();

        for(int i=0; i<(1 << nums.length); i++) {
            List<Integer> curr = new ArrayList<>();

            for(int j=0; j<nums.length; j++) {
                if((i & (1 << j)) != 0) curr.add(nums[j]);
            }
            Collections.sort(curr);
            set.add(curr);
        }
        
        List<List<Integer>> res = new ArrayList<>(set);
        
        return res;
    }
}