
class Solution {
    public String reverseWords(String s) {
        String[] arr = s.split(" ");
        String result = "";
        for (int i = 0; i < arr.length; i++) {
            StringBuilder sb = new StringBuilder(arr[i]);
            result += sb.reverse().toString();
            if (i < arr.length - 1) {
                result += " ";
            }
        }
        return result;
    }
}
