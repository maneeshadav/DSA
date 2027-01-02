class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int threshold=nums.length/3;
        HashMap<Integer,Integer>map=new HashMap<>();
        List<Integer>result=new ArrayList<>();
        for(int num:nums){
            int count=map.getOrDefault(num,0)+1;
            map.put(num,count);
            if(count==threshold+1){
                result.add(num);
            }if(result.size()==2){
                continue;
            }
        }return result;
    }
}