class Solution {
    public long findPermutationDifference(String s, String t) {
        int n=s.length();
        ArrayList<Integer>[] arrs=new ArrayList[26];
        ArrayList<Integer>[] arrt=new ArrayList[26];
        for(int i=0; i<26; i++){
            arrs[i]=new ArrayList<>();
            arrt[i]=new ArrayList<>();
        }
        for(int i=0; i<n; i++){
            arrs[s.charAt(i)-'a'].add(i);
            arrt[t.charAt(i)-'a'].add(i);
        }
        long ans=0;
        for(int i=0; i<26; i++){
            ArrayList<Integer> S=arrs[i];
            ArrayList<Integer> T=arrt[i];
            for(int j=0; j<S.size(); j++){
                ans+=Math.abs(S.get(j)-T.get(j));
            }
        }
        return ans;
    }
}