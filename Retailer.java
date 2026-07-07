import java.util.ArrayList;


public class Retailer {


    ArrayList<Product> products = new ArrayList<>();


    public void buyProduct(Product p){

        products.add(p);

    }



    public double makePayment(){

        double total=0;


        for(Product p:products){

            total += p.getPrice();

        }


        return total;

    }



    public Product returnProduct(int id){


        for(Product p:products){


            if(p.getProductId()==id){

                products.remove(p);

                return p;

            }

        }


        return null;

    }



    public void showProducts(){


        System.out.println("\nRetailer Stock");


        for(Product p:products){

            p.displayProduct();

        }

    }

}