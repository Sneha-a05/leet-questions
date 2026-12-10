class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            hm.put(nums[i],i);
        }
        
        for(int i=0;i<operations.length;i++){
            int num=operations[i][0];
            int newNum=operations[i][1];
            int idx=hm.get(num);
            hm.remove(num);
            hm.put(newNum,idx);
            nums[idx]=newNum;
        }
        return nums;
    }
}