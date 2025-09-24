class p32
{
    public static void main(String args[])
    {
        int gardenside=150, areaofgarden;
        int swimmingpoolside=25, swimmingpool;
        areaofgarden = gardenside * gardenside;
        swimmingpool = swimmingpoolside * swimmingpoolside;
        int acutalareaofgarden = areaofgarden - swimmingpool;
        System.out.println(acutalareaofgarden);
    }
}