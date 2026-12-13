class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=1;i<sb.length();i=i+2){
            char ch=sb.charAt(i-1);
            char newChar=(char)(ch+(sb.charAt(i)-'0'));
            sb.setCharAt(i,newChar);
        }

        return sb.toString();
    }
}