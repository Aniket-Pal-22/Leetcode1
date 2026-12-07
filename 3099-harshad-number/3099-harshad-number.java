class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {

        if(x==0){
            return -1;
        }
            ;
            int a = 0;
            int y = x;
            while(y!=0){
                int b = y%10;
                a +=b;
                y = y/10;
            }
            if(x%a==0){
                return a;
            }
        
        
        return -1;
    }
}