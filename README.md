steps and Intuition

the smooth descent period is like a subarray. if a continuous descent segment has size n it will generate n*(n+1)/2 subarrays — that is how many smooth descent periods are possible inside that segment. the main thing: if an array segment of size n is descending by exactly 1 each step, then all its subarrays are also smooth descent periods.

algorithm

I will initialize the stack ds.
I will iterate from 0 -> n-1:

if st is empty, just push the value.

if st.peek() - value == 1 push into st.

else count += st.size() * (st.size() + 1) / 2; then clear st and push the current value.
