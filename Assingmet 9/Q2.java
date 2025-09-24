class Book{
    private String title; 
    private String authore;
    private int price;

    public void SetData(String title, String authore, int price){
        this.title = title;
        this.authore = authore;
        this.price = price;

    }
    public void setA(String title){
            this.title = title;
    }
    public void setB(String authore){
        this.authore = authore;
    } 
    public void setC(int price){
        this.price = price;
    }
    public void display(){
        System.out.println("title " + title + " authore " + authore + " price " + price);

    }
}

class Test{
    public static void main(String args[]){
        Book obj = new Book();
        obj.SetData("hello", "Meet", 230);
        obj.display();
        obj.setA("time");
        obj.setB("pawan");
        obj.setC(200);
        obj.display();

    }
}
