
public class largestnum {
    public static int getlargest(int number[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0;i< number.length;i++){
            if(number[i]>largest){
                largest = number[i];
            }

        }
        return largest;
    }
    public static void main(String[] args) {
        int number[]={2,3,4,5,6,7};
        int largest=getlargest(number);
        System.out.println(largest);
    }
}
