class Solution {
    public double findMaxAverage(int[] nums, int k) {
          int n = nums.length;
      
int sum=0;
        for (int i = 0; i < k; i++) {
                sum=sum+nums[i];
            }
            int max=sum;
    
        for(int j=k;j<n;j++) {
        sum=sum+nums[j]-nums[j-k];
        if(max<sum){
            max=sum;
        }
        }
        

 return (double) max / k;   
  }
}