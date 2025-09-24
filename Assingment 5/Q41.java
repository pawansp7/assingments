import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two number");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int max;
        int lcm=0;
        if(a>b){
            max=a;
        } 
        else {
            max=b;
        }
        while(true){
            if(max%a==0 && max%b==0){
             lcm = max;
                break;
           }  
           max++;
        } 
        System.out.println(lcm);
    }
}


