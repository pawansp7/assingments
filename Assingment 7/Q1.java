import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++)
        {
            int element=sc.nextInt();
            arr[i]=element;
        }

        for(int i=0;i<arr.length;i++)
        {
         System.out.println(arr[i]);
        }
        for(int i=0; i<arr.length; i++){
            // System.out.print("enter 1");
            for(int j=i+2; j<arr.length; j++){
                // System.out.print("enter 2");
                if(arr[i+1]>arr[i] && arr[i+1]>arr[j]){
                    
                    System.out.println(arr[i+1]);
                    break;

                }
                
            }
        }

        

    }
}