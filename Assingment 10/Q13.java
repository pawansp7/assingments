import java.util.ArrayList;
class Inventory{
    ArrayList<Product> pr = new ArrayList<>();

    public void addProduct(Product p){
        pr.add(p);
    }
    public void removeProduct(Product p){
        pr.remove(p);
    }

    public void display(){
        for(Product el : pr){
            System.out.println("Product "+el.getDetails());
        }
    }

    public void inventorySize(){
        if (pr.size() <= 10){
            System.out.println("Inventroy is low");
        }
        else if(pr.size() > 10 && pr.size()<=100){
            System.out.println("Enough Inventory");
        }
        else {
            System.out.println("Inventory is full...");
        }
    }
}

class Product{
    private String product;

    public Product(String p){
        this.product = p;
    }
    public String getDetails(){
        return this.product;
    }
}

class Test{
    public static void main(String args[]){
        Product p = new Product("sugar");
        Product p1 = new Product("oil");
        Product p2 = new Product("poha");
        Product p3 = new Product("sev");

        Inventory i = new Inventory();
        i.addProduct(p);
        i.addProduct(p1);
        i.addProduct(p2);
        i.addProduct(p3);

        i.display();
        i.inventorySize();
    }
}