class Solution {
    public int singleNumber(int[] nums) {
       int ans=0;
       for(int bit=0;bit<32;bit++){
           int bitsum=0;
           for(int num:nums){
                bitsum+=(num>>bit)&1;
           }
           if(bitsum%3!=0){
               ans |=(1<<bit);
           }
        }
        return ans; 
    }
}