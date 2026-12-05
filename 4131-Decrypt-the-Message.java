class Solution {
    public String decryptMessage(String s) {
        String str[]=s.split(" ");
        StringBuilder ans=new StringBuilder();
        for(String token: str){
            int indx=token.indexOf("#");
            String word=token.substring(0,indx);
            int key=Integer.parseInt(token.substring(indx+1));

            for(int i=0;i<word.length();i++){
                char ch=word.charAt(i);
                int pos=ch-'a';
                pos=pos-(key%26);
                if(pos<0){
                    pos+=26;
                }
                char decrypt= (char)(pos+'a');
                ans.append(decrypt);
            }
            ans.append(" ");
        }
        ans.setLength(ans.length()-1);
        return ans.toString();
    }
}