
class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
        boolean ans = false;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<n;i++){
            ans=set.add(nums[i]);
            if(ans==false){
                return true;
            }
        }
        return false;
    }
}