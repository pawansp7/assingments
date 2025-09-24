class p24
{
    public static void main(String args[])
    {
        double bricklong=25, brickwide=10, brickthick=7.5, volumeofbrick;
        double walllong=20, wallwide=2, wallthick=0.75, volumeofwall;
        volumeofbrick = bricklong * brickwide * brickthick;
        volumeofwall = walllong * wallwide * wallthick;
        double totalbricks = volumeofwall / volumeofbrick;
        double cost = totalbricks * 900;
        System.out.println(cost);

        
    }}