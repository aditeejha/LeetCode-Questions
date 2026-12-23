class Solution {
    public long appealSum(String s) {
        int n=s.length();
        int[]freq= new int[26];
        long current = 0, sum = 0;
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            current += i + 1 - freq[ch];
            sum+= current;
            freq[ch] = i + 1;
        }
        return sum;
    }
}