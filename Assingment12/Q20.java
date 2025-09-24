/*Create class Tile to store the edge length of a square tile , and create another class Floor to store
 length and width of a rectangular floor. Add method totalTiles(Tile t) in Floor class with Tile as
 argument to calculate the whole number of tiles needed to cover the floor completely*/

 class Tile{
    private double length;

    public Tile(double length){
        this.length = length;
    }
    public double getArea() {
        return length * length;
    }
 }
class Floor{
    private double length;
    private double width;

    public Floor(double length, double width){
        this.length = length;
        this.width = width;
    }
    public double totalTiles(Tile t){
       double floorarea = length * width;
       double tilearea = t.getArea();
       double totaltiles = floorarea / tilearea;
       return totaltiles;
    }
}
class TestMain{
    public static void main(String[] args) {
        Tile t = new Tile(30);

        Floor f = new Floor(30, 60);
        int total = (int)f.totalTiles(t);

       System.out.println("Required tiles "+total);
    }
}
