class Product{
    private String productId;
    private String name;
    private int quantity;
    private int price;

    public  void SetData(String productId, String name, int  quantity, int price){
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
    public void setA(String productId) {
        this.productId = productId;
    }
    public void setB(String name) {
        this.name = name;
    }
    public void setC(int quantity) {
        this.quantity = quantity;
    }
    public void setD(int price) {
        this.price = price;
    }
    public void calculate(int quantity, int price) {
       System.out.println("Result " + (quantity * price));
       
    }
    public int display(int quantity, int price) {
        return quantity * price;
    }
}

class Test{
    public static void main(String args[]){
        Product obj = new Product();
        obj.setA("ABC");
        obj.setB("C");
        obj.setC(2);
        obj.setD(13);
        obj.calculate(2,12);
        int result = obj.display(1,10);
        System.out.println(":" + result);
        
        
    }
}