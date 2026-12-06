class Solution {
    int parent[];
    int size[];
    public int find(int x){
        if(parent[x]!=x){
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }
    public void union(int a,int b){
        int roota=find(a);
        int rootb=find(b);

        if(roota==rootb)
        return;

        if(size[roota]<size[roota]) {
            parent[roota]=rootb;
            size[rootb]+=size[roota];
        } 
        else {
            parent[rootb]=roota;
            size[roota]+=size[rootb];
        }
    }
    public int minOperations(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        int index=0;
        for(int num: nums){
            if(!map.containsKey(num)){
                map.put(num,index++);
            }
        }
        parent=new int[index];
        size=new int[index];

        for(int i=0;i<index;i++){
            parent[i]=i;
            size[i]=1;
        }
        for(int i=0;i<n/2;i++){
            int a=map.get(nums[i]);
            int b=map.get(nums[n-1-i]);

            if(a!=b)
            union(a,b);
        }

        int ans=0;
        for(int i=0;i<index;i++){
            if(find(i)==i){
                ans+=size[i]-1;
            }
        }
        return ans;
    }
}