class p43
{
    public static void main(String args[])
    {
        double height=4, slantheight=5, cost=10, radius, volume;
        radius = Math.sqrt(slantheight * slantheight - height * height);
        volume = 3.14 * radius * radius;
        cost = volume * 10;
        System.out.println(cost);
    }
}