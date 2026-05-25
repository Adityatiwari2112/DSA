public class Binary {
    public static int Binarysearch(int numbers[],int key) {
        int start=0,end=numbers.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(numbers[mid]==key){
                return mid;
            }
            if(numbers[mid]>key){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int numbers[]={1,2,3,4,5,6,7};
        int key=5;
        int index=Binarysearch(numbers, key);
        if(index== -1){
            System.out.println("Not found");
        }else{
            System.out.println("Found at index "+index);
        }
    }
}
