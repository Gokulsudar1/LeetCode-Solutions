class Solution {
    public String truncateSentence(String s, int k) {
        String result = "";
        int count = 0;
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == ' ') {
                count++;
            }
            if(count == k) {
                return result;
            }
            result += s.charAt(i);
        }
        return result;
    }
}