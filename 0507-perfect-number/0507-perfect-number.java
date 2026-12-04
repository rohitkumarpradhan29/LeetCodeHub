class Solution {
    public boolean checkPerfectNumber(int num) {
        int n = num;
        long sum = 0 ;
        for(int i = 1 ; i < num ; i++){
            if(num % i == 0){
                sum += (long)i;
            }
        }

        if(sum == n){
            return true;
        }else{
            return false;
        }
    }
}