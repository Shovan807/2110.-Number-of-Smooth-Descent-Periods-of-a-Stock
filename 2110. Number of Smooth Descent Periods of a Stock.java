class Solution {
    public long getDescentPeriods(int[] prices) {

        

        Stack<Integer> st=new Stack<>();
        
       long count=0;

       int l=0;
       while(l<prices.length){
        if(st.isEmpty()) st.push(prices[l]);
        
        else if(st.peek()-prices[l]==1) st.push(prices[l]);

        else {
            long size = st.size();  
            count+=size*(size+1)/2;
            st=new Stack<>();
            st.push(prices[l]);
        }
        l++;
       }
       long size = st.size();  
       count+=size*(size+1)/2;
       return count;
    }
}
