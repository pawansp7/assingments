import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the data size");
        int size = sc.nextInt();

        int arr[] = new int[size];

        for(int i=0; i<size; i++){
            System.out.println("enter the value's");
            arr[i] = sc.nextInt();

        } int sum = 0;
        System.out.println("sum of given value's");
        for(int i=0; i<size; i++){
            sum = sum+arr[i];
            
        }  System.out.println(sum);
    }
}