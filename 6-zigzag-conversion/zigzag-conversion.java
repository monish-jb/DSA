class Solution {
    public String convert(String s, int numRows) {
        if(s.length()==1 ||numRows==1) return s;
        List<List<Character>> list =new ArrayList();
        int k=0;
        int destination=1;
         for (int i = 0; i < numRows; i++) {
            list.add(new ArrayList<>());
        }
        for(int i=0;i<s.length();i++){
            list.get(k).add(s.charAt(i));
            if(k==numRows-1){
                destination=-1;
            }
            else if(k==0){
                destination=1;
            }
            k+=destination;
        }
        String z="";
        for(List<Character> a:list){
            for(char c:a){
                z+=c;
            }
        }
        return z;
    }
}