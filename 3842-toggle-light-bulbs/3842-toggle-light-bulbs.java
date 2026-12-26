class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean flag[]=new boolean[101];
        for(int i:bulbs){
            flag[i]=flag[i]?false:true;
        }
        ArrayList<Integer> result=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(flag[i]){
                result.add(i);
            }
        }
        return result;
    }
}