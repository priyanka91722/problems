class Solution {
    public String reverseWords(String s) {

        String word = "";
        String result = "";

        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) != ' ') {
                word = s.charAt(i) + word;
            }
            else {
                if (!word.equals("")) {
                    result = result + (result.equals("") ? "" : " ") + word;
                    word = "";
                }
            }
        }

        if (!word.equals("")) {
            result = result + (result.equals("") ? "" : " ") + word;
        }

        return result;
    }
}