class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>onbulbs=new ArrayList<>();
        for(int bulb:bulbs){
            if(onbulbs.contains(bulb)){
                onbulbs.remove(Integer.valueOf(bulb));
            }else{
                onbulbs.add(bulb);
            }
        }Collections.sort(onbulbs);
        return onbulbs;
    }
}