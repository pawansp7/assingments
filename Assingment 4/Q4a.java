import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
       Scanner sc = new Scanner(System.in);
       System.out.println("enter a munber");
       int number = sc.nextInt();
       int i = 1, sum = 0;
       while(i <= number){
        if(i % 2 == 0){ sum -= i;}
        else{sum += i;}
        i++;
       } System.out.println("sum of all number " + sum);
       
        
    }
}


