import java.util.ArrayList;

class Wholesaler {


    ArrayList<Product> stock = new ArrayList<>();


    public void purchase(Product p){


        stock.add(p);

        System.out.println("Product purchased from Factory");

    }



    public void sellProduct(int id, Retailer retailer){


        for(Product p: stock){


            if(p.getProductId()==id){


                retailer.buyProduct(p);

                stock.remove(p);

                System.out.println("Product sold to Retailer");

                return;

            }

        }


        System.out.println("Product not available");

    }



    public void showStock(){

        System.out.println("\nWholesaler Stock");

        for(Product p:stock){

            p.displayProduct();

        }

    }

}