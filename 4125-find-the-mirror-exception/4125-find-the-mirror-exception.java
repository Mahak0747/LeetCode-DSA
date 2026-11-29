class Solution {
    private static int reverse(int n){
        int ans=0;
        while(n>0){
            ans*=10;
            ans+=n%10;
            n/=10;
        }
        return ans;
    }
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int i:nums)set.add(i);
        for(int i:nums){
            if(!set.contains(reverse(i)))return i;
        }
        return -1;
    }
}