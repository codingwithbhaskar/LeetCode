// recursive approach

// class Solution {
//     public int addDigits(int num) {
//         if (num == 0) {
//             return 0;
//         }
//         return 1 + (num - 1) % 9;
//     }
// }

//iterative approach
class Solution {
    public int addDigits(int num) {
        if (num==0)
            return 0;
        while (num >= 10) {
            int digitSum = 0;
            while (num > 0) 
            {
                digitSum += num % 10;
                num /= 10;
            }
            num = digitSum;
        }
        return num;
    }
}
