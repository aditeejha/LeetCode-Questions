class Solution {
    public boolean isPalindrome(String s) {
        String u=s.toLowerCase();
        String v=u.replaceAll("[^a-zA-Z0-9]", "");
        int i=0;
        int j=v.length()-1;
        while(i<=j){
            if(v.charAt(i)==v.charAt(j)){
                i++;
                j--;
            }
            else return false;
        }
        return true;
    }
}