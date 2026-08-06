
import java.util.Scanner;

public class linearSearch {

    public static int linearSearch(int Arr[],int key){
        for(int i =0;i<Arr.length;i++){
            if(Arr[i]==key){
                return  i;
            }
        }
        return  -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of element in array");
        int element=sc.nextInt();
         System.out.println("Enter the Element of array");
        int Arr[]=new int[element];
         for(int i=0;i<element;i++){
            
        Arr[i]=sc.nextInt();
        //   System.out.println(Arr[i]);
        }
        
       
        System.out.println("Enter the key ");
        int key=sc.nextInt();
        
        int index=linearSearch(Arr, key);
        if(index== -1){
            System.out.println("Not found");
        }else{
            System.out.println("Found at index "+index);
        }
       
       
    }
}
