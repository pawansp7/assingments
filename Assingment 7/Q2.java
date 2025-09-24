import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int minium=0, maximam=0;

        for(int i=0; i<arr.length; i++){
            int element = sc.nextInt();
            arr[i] = element;
        } 
        for(int i=0; i<arr.length; i++){
            for (int j=1; j<arr.length; j++){
                if(arr[i]<arr[j]){
                    if(arr[i]<minium)
                    minium = arr[i];
                }
                else if(arr[i]>arr[j]){
                    maximam = arr[i];
                }
            }
        } 
        System.out.println("min "+minium);
        System.out.println("max "+maximam);
    }
}
