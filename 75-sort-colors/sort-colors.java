class Solution {
    public void sortColors(int[] nums) {
        int[] count=new int[3];
        for(int num:nums){
            count[num]++;
        }
        int ind=0;
        for(int c=0;c<3;c++){
            while(count[c]>0){
                nums[ind++]=c;
                count[c]--;
            }
        }
    }
}