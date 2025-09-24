import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of n");
        int n = sc.nextInt();
        int first=1, second=2, i=1, next=1;
        System.out.println(first +" \n"+ second);
        while(i <= (n-2))
        {   next = first * second;
            first = second;
            second = next;
            System.out.println(next);

         i++;

        } System.out.println(next);
    }
}