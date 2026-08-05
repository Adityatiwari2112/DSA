
public class Maxsubarray3 {
    public static void kadanes(int number[]){
       
        
        boolean allNegative = true;
        int maxElement = number[0];
        
        for (int num : number) {
            if (num >= 0) {
                allNegative = false;
            }
            if (num > maxElement) {
                maxElement = num;
            }
            
        }
        if(allNegative){
        System.out.println("Max subarray sum is :"+ maxElement);
           
       }
        
        int ms=Integer.MIN_VALUE;
        int cs=0; 
       if(!allNegative){
        for(int i=0;i<number.length;i++){
            cs+=number[i];
            if(cs<0){
                cs=0;
            }
            ms=Math.max(cs, ms);
        }
        System.out.println("Max subarray sum is :"+ms);
       
    }
}
    public static void main(String[] args) {
        int number[]={-2,-3,-4,-1,-3};
        kadanes(number);
    }
    
}
