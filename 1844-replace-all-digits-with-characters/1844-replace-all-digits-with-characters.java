class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder result=new StringBuilder();
        int i;
        for(i=1;i<n;i+=2){
            char ch=s.charAt(i-1);
            int shift=s.charAt(i)-'0';
            result.append(ch).append((char)(ch+shift));
        }
        if((n&1)==1){
            result.append(s.charAt(n-1));
        }
        return result.toString();
    }
}