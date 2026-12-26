class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map=new HashMap();
        ArrayList<Integer> list =new ArrayList();
        for(int i=0;i<bulbs.size();i++)
        {
            int bulb=bulbs.get(i);
            if (!map.containsKey(bulb)) {
                map.put(bulb, 1);
            } else {
                map.put(bulb, 1 - map.get(bulb));
            }
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (Objects.equals(entry.getValue(),1)) {
                list.add(entry.getKey()); 
            }
        }
        Collections.sort(list);
        return list;
    }
}