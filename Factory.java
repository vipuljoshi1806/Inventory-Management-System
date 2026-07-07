import java.util.ArrayList;

public class Factory {

    ArrayList<Product> products = new ArrayList<>();


    public void addProduct(Product p){

        products.add(p);

        System.out.println("Product Added in Factory");
    }


    public void showProducts(){

        System.out.println("\nFactory Stock");

        for(Product p : products){

            p.displayProduct();

        }
    }


    public Product giveProduct(int id){

        for(Product p : products){

            if(p.getProductId()==id){

                return p;

            }
        }

        return null;
    }

}