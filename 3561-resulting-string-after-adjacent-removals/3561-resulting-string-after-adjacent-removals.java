class Solution {
    public String resultingString(String s) {
        StringBuilder result=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(result.length()<1){
                result.append(ch);
                continue;
            }
            int top=result.charAt(result.length()-1);
            if(Math.abs(top-ch)==1 || (top=='a' && ch=='z') || (top=='z' && ch=='a')){
                result.deleteCharAt(result.length()-1);
                continue;
            }
            result.append(ch);
        }
        return result.toString();
    }
}