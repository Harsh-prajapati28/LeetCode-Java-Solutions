class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Boolean> map=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            if(map.containsKey(bulbs.get(i))){
                map.put(bulbs.get(i),!(map.get(bulbs.get(i))));
            }
            else{
                map.put(bulbs.get(i),true);
            }
        }
        List<Integer> list=new ArrayList<>();
        for(Map.Entry<Integer,Boolean> entry:map.entrySet()){
            if(entry.getValue()){
                list.add(entry.getKey());
            }
        }
        Collections.sort(list);
        return list ;
    }
}