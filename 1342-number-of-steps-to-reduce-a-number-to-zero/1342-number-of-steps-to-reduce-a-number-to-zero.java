// class Solution {
//     public int numberOfSteps(int num) {
//         int count =0;
//         int n = num;
//         while(n>0){
//             if( n%2 == 0){
//             n/=2;
//             count++;
//             } else {
//             n-=1;
//             count++;
//             }
//         }
//         return count;
//     }
// }

class Solution {
    public int numberOfSteps(int num) {
        if(num==0) return 0;
       if(num % 2 == 0){
            return numberOfSteps(num/2) +1;     
       }
        return numberOfSteps(num-1) + 1; 
    }
}