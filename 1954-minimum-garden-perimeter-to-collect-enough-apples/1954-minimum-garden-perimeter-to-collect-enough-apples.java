class Solution {
    public long minimumPerimeter(long neededApples) {
        long l = 1, h = 100000;
        while (l < h) 
        {
            long m = (l + h) / 2;

            if (2 * m * (m + 1) * (2 * m + 1) >= neededApples) 
            {
                h = m;
            } else 
            {
                l = m + 1;
            }
        }
        return 8 * l;
    }
}
