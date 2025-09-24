import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the data");
        int data = sc.nextInt();

        int arr[] = new  int[data];

        for(int i=0; i<data; i++){
        System.out.println("enter the value on data");
        arr[i] = sc.nextInt();}

        System.out.println("value of data enter by you");

        for (int i=0; i<data; i++)
        System.out.println(arr[i]);

    } 

}