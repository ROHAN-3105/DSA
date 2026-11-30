class Solution {
    public int removeDuplicates(int[] nums) {
        TreeSet<Integer> set= new TreeSet<>();
        int n= nums.length;

        for(int i=0;i<n;i++){
                set.add(nums[i]);
            
        }

        int k=0;
        for(int num:set){
            nums[k++]=num;
        }


        return k;

        
    }
}