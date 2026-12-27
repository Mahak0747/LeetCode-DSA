class Solution {
    public int countPrefixes(String[] words, String s) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String str:words)map.put(str,map.getOrDefault(str,0)+1);
        StringBuilder sb=new StringBuilder();
        int ans=0;
        for(char ch:s.toCharArray()){
            sb.append(ch);
            if(map.containsKey(sb.toString()))ans+=map.get(sb.toString());
        }
        return ans;
    }
}