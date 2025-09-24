import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of data");
        int size = sc.nextInt();

        int arr[] = new int[size];

        for(int i=0; i<size; i++){
            System.out.println("enter the value's");
            arr[i] = sc.nextInt();
        } 
            int evensum = 0, oddsum=0;
        for(int i=0; i<size; i++){
            if (arr[i] % 2==0)
            evensum = evensum + arr[i];
            else
            oddsum = oddsum + arr[i];
        }
        System.out.println("evensum " +evensum);
        System.out.println("odd sum " +oddsum);
    }
}
