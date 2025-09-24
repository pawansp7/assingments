class Movie{
    private String name;
    private String  genre;
    private double rating;

    public void SetData(String name, String genre, double rating){
        this.name = name;
        this.genre = genre;
        this.rating = rating;
    }

    public void setA(String name){
        this.name = name;
    }
    public void setB(String genre){
        this.genre = genre;
    }
    public void setC(double rating){
        this.rating = rating;
    }
    public void isHit(){
        if (rating > 8)
        System.out.println("true");
        else 
        System.out.println("Not Hit");
    }
    
}

class Test{

    public static void main(String args[]){
        Movie obj = new Movie();
        obj.setA("abc");
        obj.setB("cls");
        obj.setC(5);
        obj.isHit();
    }
}