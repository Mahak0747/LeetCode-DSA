class Solution {
    public int floor(int[] arr){
        int ans=-1;
        int l=0;
        int u=arr.length-1;
        while(l<=u){
            int mid=l+(u-l)/2;
            if(arr[mid]<0){
                ans=mid;
                l=mid+1;
            }
            else u=mid-1;
        }
        return ans;
    }
    public int upper(int[] arr){
        int ans=arr.length;
        int l=0;
        int u=arr.length-1;
        while(l<=u){
            int mid=l+(u-l)/2;
            if(arr[mid]>0){
                ans=mid;
                u=mid-1;
            }
            else l=mid+1;
        }
        return ans;
    }
    public int maximumCount(int[] nums) {
        int neg=floor(nums)+1;
        int pos=nums.length-upper(nums);
        return Math.max(neg,pos);
    }
}