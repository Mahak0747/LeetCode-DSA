class Solution {
    public int secondHighest(String s) {
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        int i=arr.length-1;
        for(; i>=0; i--){
            if(Character.isDigit(arr[i]))break;
        }
        if (i < 0) return -1;
        i--;
        for(; i>=0; i--){
            if(arr[i]!=arr[i+1])return arr[i]-'0';
        }
        return -1;
    }
}