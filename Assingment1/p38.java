class p38
{
    public static void main(String args[])
    {
        double radius=10, volume=1287, height, surfacearea;
        height = volume / 3.14 * radius * radius;
        surfacearea = 2 * 3.14 * radius * (height + radius);
        System.out.println(surfacearea);
    }
}