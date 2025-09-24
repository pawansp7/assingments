class p21
{
    public static void main(String args[])
    {
        // int bricklength=15, brickbreadth=8, brickheight=5, volumeofbrick;
        // int walllength=1500, wallbreadth=1000, wallheight=800, volumeofwall;
        // volumeofbrick = bricklength * brickbreadth * brickheight;
        // volumeofwall = walllength * wallheight * wallheight;
        // float  numberofbricks = volumeofwall / volumeofbrick;
        // System.out.println(numberofbricks);
        int bl=15,bb=8,bh=5;
        int wl=1000,wb=800,wh=1500;
        int volumeofbrick=bl*bh*bb;
        int volumeofwall=wb*wh*wl;
        float total= volumeofwall/volumeofbrick;
        System.out.println(total);


    }
}