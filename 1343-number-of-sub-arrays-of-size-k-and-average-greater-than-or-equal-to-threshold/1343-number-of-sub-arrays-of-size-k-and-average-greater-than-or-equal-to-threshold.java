class Solution {
    public int numOfSubarrays(int[] nums, int k, int threshold) {
         int n = nums.length;
         int count=0;
       int sum=0;
        for (int i = 0; i < k; i++) {
                sum=sum+nums[i];
            }
if(threshold<=(sum/k)){
          count++;
        }
         int max=sum;
    
        for(int j=k;j<n;j++) {
        sum=sum+nums[j]-nums[j-k];
        if(max<sum){
            max=sum;
        }
        if(threshold<=(sum/k)){
          count++;
        }
        }
 
 return count;
    }
}