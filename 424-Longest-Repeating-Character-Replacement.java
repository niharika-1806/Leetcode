class Solution {
    public int characterReplacement(String s, int k) {
        int i=0,j=0;
        HashMap<Character,Integer>freq=new HashMap<>();
        int maxfreq=0;
        int maxlength=0;

        int n=s.length();
        while(j<n){
            char ch=s.charAt(j);
            freq.put(ch,freq.getOrDefault(ch,0)+1);

            maxfreq=Math.max(maxfreq,freq.get(ch));
            while((j-i+1)-k > maxfreq){
                char c=s.charAt(i);
                freq.put(c,freq.get(c)-1);
                if(freq.get(c)==0)
                freq.remove(c);

                i++;
            }
            maxlength=Math.max(maxlength,j-i+1);
            j++;
        }
        return maxlength;
    }
}