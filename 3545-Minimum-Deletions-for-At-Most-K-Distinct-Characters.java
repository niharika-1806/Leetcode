class Solution {
    public int minDeletion(String s, int k) {
        int count=0;
        HashMap<Character,Integer>freq=new HashMap<>();
        List<Integer>list=new ArrayList<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq.put(ch,freq.getOrDefault(ch,0)+1);
        }
        for(int f: freq.values()){
            list.add(f);
        }
        Collections.sort(list);
        while(list.size()>k){
            count+=list.get(0);
            list.remove(0);
        }
        return count;
    }
}