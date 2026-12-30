class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }

        int rem=0;
         for(int i=x;i!=0;i=i/10){
            
            rem = ((rem*10)+i%10);
         }
         
         if(rem==x){
            return true;
         }else{
            return false;
         }
        
    }
}