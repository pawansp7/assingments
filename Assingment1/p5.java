class park
{
    public static void main(String args[])
    {
        int length=20,perimeter,area,coast=1600,breath,rate=25;
        area=coast/rate;
        breath=area-length;
        perimeter=2+(length*breath);
        System.out.println("area "+ area);
         System.out.println("breath "+ breath);
          System.out.println("perimeter "+ perimeter);
}}