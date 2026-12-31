class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int tsum=0;
        int n=nums.length;
        List<Integer> missing=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
              if(nums[i]>nums[j]){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
              }
            }
        }
        for (int i = 0; i < n - 1; i++) {
            for (int num = nums[i] + 1; num < nums[i + 1]; num++) {
                missing.add(num);
            }
        }
        
        return missing;
}
}