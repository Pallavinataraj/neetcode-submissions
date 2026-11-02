class Solution {
    public static boolean hasDuplicate(int[] nums) {
        // for(int i=0;i<nums.length;i++){
        //     for(int j=i+1;j<nums.length;j++){
        //         if(nums[i]==nums[j]){
        //             return true;
        //         }
        //     }
        // }
        // return false;
        // int i=0;
        // while(i<nums.length){
        //     int j=i+1;
        //     while(j<nums.length){
        //         if(nums[i]==nums[j]){
        //             return true;
        //         }
        //         j++;
        //     }
        //     i++;
        // }
        // return false;
        HashSet<Integer> h=new HashSet<>();
        for(int x:nums){
            if(h.contains(x)){
                return true;
            }
            h.add(x);
        }
        return false;
    }
}