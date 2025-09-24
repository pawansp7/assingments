class p23
{
    public static void main(String args[])
    {int length=15, breadth=9, height=12, volumeofcarton;
    int cubeboxside = 3, volumeofcubebox;
    volumeofcarton = length * breadth * height;
    volumeofcubebox = cubeboxside * cubeboxside * cubeboxside;
    int numberofcubes = volumeofcarton / volumeofcubebox;
    System.out.println(numberofcubes);
    }
}