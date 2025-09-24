class Mobile{
    private String brand;
    private String  model;
    private int price;

    public void SetData(String brand, String model, int price){
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public void setA(String brand){
        this.brand = brand;
    }
    public void setB(String model){
        this.model = model;
    }
    public void setC(int price){
        this.price = price;
    }
    public void affordable(){
        if(price  < 20000)
        System.out.println("affordable");
        else  
        System.out.println("not affordable");
        
    }
    public boolean display(int price){
       return price < 20000;
         
    }
    
}

class Test{

    public static void main(String args[]){
        Mobile obj = new Mobile();
        obj.setA("pawan");
        obj.setB("xyz");
        obj.setC(32000);
        obj.affordable();

        boolean result = obj.display(150000);
        System.out.println(result);
    }
}