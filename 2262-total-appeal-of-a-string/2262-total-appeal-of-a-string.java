class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        for (int i=0; i<26; i++){
            last[i] = -1;
        }
        long result = 0;
        for (int i=0; i<n; i++){
            int index = s.charAt(i) - 'a';
            result += (long)(i-last[index])*(n-i);
            last[index]=i;
        }
        return result;
    }
}