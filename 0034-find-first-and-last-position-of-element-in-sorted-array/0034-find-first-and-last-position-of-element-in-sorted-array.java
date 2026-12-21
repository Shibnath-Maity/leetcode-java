class Solution {
    public int[] searchRange(int[] nums, int target) {
       int first=-1;
       int last=-1;
       int n=nums.length;

       int low=0;
       int high=n-1;

     
       while(low<=high){
        int mid=(low+high)/2;
        if(target>nums[mid]){
            low=mid+1;
        }else if(target<nums[mid]){
            high=mid-1;
        }else{
            first=mid;
            high=mid-1;
        }

       }
       
 low=0;
        high=n-1;
 
          while(low<=high){
        int mid=(low+high)/2;
        if(target>nums[mid]){
            low=mid+1;
        }else if(target<nums[mid]){
            high=mid-1;
        }else{
            last=mid;
            low=mid+1;
        }

       }
 

return new int[]{first,last};

        
    }
}