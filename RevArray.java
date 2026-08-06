public class RevArray {
    public static void ReverseArr(int N[]){
        int First=0,Last=N.length-1;
        while(First<Last){
            int Temp=N[Last];
            N[Last]=N[First];
            N[First]=Temp;
            First++;
            Last--;
        }

    }
    public static void main(String[] args) {
        int N[]={2,4,6,8,10};
        ReverseArr(N);
        for(int i=0;i<N.length;i++){
            System.out.print(N[i]+" ");
        }
        System.out.println("");
        
    }
}
