import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("hypotenus");
        Double hypotenus  = sc.nextDouble();
        System.out.println("rightangletrangle");
        Double rightangletrangle = sc.nextDouble();
        Double lengthofotherside = Math.sqrt((hypotenus * hypotenus) - (rightangletrangle * rightangletrangle));
        System.out.println("lengthofotherside " + rightangletrangle);

    }
}