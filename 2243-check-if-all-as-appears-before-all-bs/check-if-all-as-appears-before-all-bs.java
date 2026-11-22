class Solution {
    public boolean checkString(String s) {
        boolean yes = true;

        for(char ch : s.toCharArray()){
            if(ch == 'a' && !yes) return false;

            if(ch == 'b') yes = false;
        }
        return true;
    }
}