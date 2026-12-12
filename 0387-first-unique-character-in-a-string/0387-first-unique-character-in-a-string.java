class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character,Integer> fre=new HashMap<>();
        int count=-1;
        for(int i=0;i<s.length();i++){
            if(fre.containsKey(s.charAt(i))){
                int val=fre.get(s.charAt(i))+1;
                fre.replace(s.charAt(i),val);
            }else{
                fre.put(s.charAt(i),1);
            }
        }
        for(int i=0;i<s.length();i++){
            if(fre.get(s.charAt(i))==1){
                count=i;
                break;
            }
        }
        return count;
    }
}