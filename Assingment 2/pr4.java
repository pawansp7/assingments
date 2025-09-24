import  java.util.Scanner;
class Test{
public static void main(String args[]){

    Scanner  sc = new Scanner(System.in);
    int landlong=300, landwide=150, rate=6;
    System.out.println("landlong");
    landlong = sc.nextInt();
    System.out.println("landwide");
    int wide =  sc.nextInt();
    int area = (landlong * landwide);
    int  tilingcost = area / rate;
    System.out.println("area" + area);
    System.out.println("tilling cost" + tilingcost);

}

    }