class Solution {
    public int secondHighest(String s) {
        int max1=-1,max2=-1;
        for(char ch:s.toCharArray()){
            if(Character.isLetter(ch)){
                continue;
            }
            int d=ch-'0';
            if(max1<d){
                max2=max1;
                max1=d;
            }
            else if(max2<d && max1!=d){
                max2=d;
            }
        }
        return max2;
    }
}