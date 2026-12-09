class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m=s.length();
        int n=sub.length();
        boolean [][]possible=new boolean[128][128];

        for(char []map: mappings){
            possible[map[0]][map[1]]=true;
        }
        for(int i=0;i<=m-n;i++){
            boolean valid=true;
            for(int j=0;j<n;j++){
                char a=sub.charAt(j);
                char b=s.charAt(i+j);

                if(a!=b && !possible[a][b]){
                    valid=false;
                    break;
                }
            }
            if(valid)
            return true;
        }
        return false;
    }
}