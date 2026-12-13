class Solution {
    private static long sum(int n){
        long sum=0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        if(d>=nums.length)return 0;
        Map<Long,Integer> map=new HashMap<>();
        int l=0;
        long c=0;
        for(int i=d; i<nums.length; i++){
            while (i - l >= d){
                long leftSum=sum(nums[l]);
                map.put(leftSum,map.getOrDefault(leftSum,0)+1);   
                l++;
            }
            long s=sum(nums[i]);
            c += map.getOrDefault(s, 0);
        }
        return c;
    }
}