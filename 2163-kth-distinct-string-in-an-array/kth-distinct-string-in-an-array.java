class Solution {
    public String kthDistinct(String[] arr, int k) {
        int i=0;
        HashMap<String,Integer> map=new HashMap();
        for(String a:arr){
            if(map.containsKey(a))map.put(a,map.get(a)+1);
            else map.put(a,1);
        }
        for(String a:arr){
            if(map.get(a)==1)i++;
            if(i==k)return a;
        }
        return "";
    }
}