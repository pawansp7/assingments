class p26
{
    public static void main(String args[])
    {
        double pathlong=120, pathbreadth=2.4, areaofpath;
        double bricklong=24, brickbreadth=15, areaofbrick;
        areaofpath = pathlong * pathbreadth;
        areaofbrick = bricklong * brickbreadth;
        double totalbricks = areaofpath / areaofbrick;
        System.out.println(totalbricks);
    }
}