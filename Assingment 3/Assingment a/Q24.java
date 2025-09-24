import java.util.Scanner;

class Test {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count500 = 0;
        int count100 = 0;
        int count200 = 0;
        int count50 = 0;
        int count10 = 0;


        if(n >= 500){
            count500 = n / 500;
            n = n%500;
        }

        if(n >= 200){
            count200 = n / 200;
            n = n%200;
        }

        if(n >= 100){
            count100 = n / 100;
            n = n%100;
        }

        

        if(n >= 50){
            count50 = n / 50;
            n = n%50;
        }

        if(n >= 10){
            count10 = n / 10;
            n = n%10;
        }

        System.out.println(count500 + " is the count of 500 rupee note.");
        System.out.println(count200 + " is the count of 200 rupee note.");
        System.out.println(count100 + " is the count of 100 rupee note.");
        System.out.println(count50 + " is the count of 50 rupee note.");
        System.out.println(count10 + " is the count of 10 rupee note.");

    }
}