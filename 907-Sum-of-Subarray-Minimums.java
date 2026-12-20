class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n=arr.length;
        int mod=1000000007;
        long count=0;

        Stack<Integer>st=new Stack<>();
        int prev[]=new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            if(st.isEmpty())
            prev[i]=-1;
            else
            prev[i]=st.peek();

            st.push(i);
        }
        st.clear();

        int next[]=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            if(st.isEmpty())
            next[i]=n;
            else
            next[i]=st.peek();

            st.push(i);
        }
        for(int i=0;i<n;i++){
            long left=i-prev[i];
            long right=next[i]-i;

            long ans= (long)arr[i]*left*right;
            count= (count+ans) %mod;
        }
        return (int)count;
    }
}