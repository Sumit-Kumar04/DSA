class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=1;i<s.length();i+=2){
           
            char c = s.charAt(i - 1);
            int n = s.charAt(i) - '0';

            sb.append(c);
            sb.append((char)(c + n));
        }
        if (s.length() % 2 != 0) {
            sb.append(s.charAt(s.length() - 1));
        }

        return sb.toString();
    }
}