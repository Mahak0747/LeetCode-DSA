class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] arr=new int[n];
        for(int i=0; i<n; i++){
            if(lights[i]>0){
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                arr[l]+=-1;
                if(r+1<=n-1)arr[r+1]+=1;
            }
        }
        ArrayList<Integer> l=new ArrayList<>();
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(sum==0) l.add(i);
        }
        int m=l.size();
        int ans=0;
        for(int i=0;i<m;){
            int j=i;
            while(j+1<m && l.get(j+1)==l.get(j)+1){
                j++;
            }
            int len=j-i+1;
            ans+=(len+2)/3;
            i=j+1;
        }
        return ans;
    }
}