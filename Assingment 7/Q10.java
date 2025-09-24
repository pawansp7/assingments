import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a =sc.nextInt();
        int arr[]=new int[a];

         for(int i=0;i<arr.length;i++)
        {
            int temp=sc.nextInt();
            arr[i]=temp;
        }
         for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();




        for(int i=0;i<arr.length;i++)
        {
            int temp=arr[i];
            arr[i]=arr[arr.length-1];
            arr[arr.length-1]=temp;
        }


         for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
        
    }
}