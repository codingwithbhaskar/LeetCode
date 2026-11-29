class Solution {
    public int maximumProduct(int[] nums, int k) {
        int MOD=1000000007;
        PriorityQueue<Integer> pq=new PriorityQueue<>();

        for(int num : nums)
            pq.add(num);

        while(k>0)
        {
            int smallest=pq.poll();
            pq.add(smallest+1);
            k--;
        }

        long product=1;
        while(!pq.isEmpty())
        {
            product=(product*pq.poll())%MOD;
        }
        return (int)product;
    }
}