class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean totalBulbs[]=new boolean[101];
        List<Integer> list=new ArrayList<>();
        Arrays.fill(totalBulbs,false);

        for(int x:bulbs){
            totalBulbs[x]=!totalBulbs[x];
        }

        for(int i=0;i<totalBulbs.length;i++){
            if(totalBulbs[i]==true){
                list.add(i);
            }
        }
        return list;
    }
}