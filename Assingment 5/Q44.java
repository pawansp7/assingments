import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        

        String ans = Integer.toString(n);
        char first = ans.charAt(0);
        char last = ans.charAt(ans.length()-1);

        String result = last + ans.substring(1, ans.length() - 1) +first;

        int answer = Integer.parseInt(result);
        System.out.println(answer);
        
        
        
       


    }
}