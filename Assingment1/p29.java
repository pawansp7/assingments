class p29
{
    public static void main(String args[])
    {
        int tileside=10, floorlength=800, floorwidth=900, totaltiles;
        int areatile, areaoffloor;
        areatile = tileside * tileside;
        areaoffloor = floorlength * floorwidth;
        totaltiles = areaoffloor / areatile;
        System.out.println(totaltiles);
    }
}