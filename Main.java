import java.util.Scanner;


public class Main {


    public static void main(String args[]){


        Scanner sc = new Scanner(System.in);


        Factory factory = new Factory();

        Wholesaler wholesaler = new Wholesaler();

        Retailer retailer = new Retailer();

        Admin admin = new Admin();



        Product p1 = new Product(101,"Laptop",50000,10);

        Product p2 = new Product(102,"Mobile",20000,20);



        factory.addProduct(p1);

        factory.addProduct(p2);



        while(true){


            System.out.println("\n======================");

            System.out.println("Inventory Management");

            System.out.println("======================");

            System.out.println("1. Factory Stock");

            System.out.println("2. Wholesaler Purchase");

            System.out.println("3. Sell To Retailer");

            System.out.println("4. Retailer Stock");

            System.out.println("5. Payment");

            System.out.println("6. Admin View");

            System.out.println("7. Exit");


            System.out.print("Enter Choice : ");

            int choice=sc.nextInt();



            switch(choice){


                case 1:

                    factory.showProducts();

                    break;



                case 2:


                    System.out.print("Enter Product ID : ");

                    int id=sc.nextInt();


                    Product product=factory.giveProduct(id);


                    if(product!=null){

                        wholesaler.purchase(product);

                    }

                    else{

                        System.out.println("Product not found");

                    }


                    break;




                case 3:


                    System.out.print("Enter Product ID : ");

                    id=sc.nextInt();


                    wholesaler.sellProduct(id,retailer);


                    break;



                case 4:


                    retailer.showProducts();

                    break;



                case 5:


                    System.out.println("Total Payment : "+retailer.makePayment());

                    break;




                case 6:


                    admin.viewFactoryStock(factory);

                    break;



                case 7:


                    System.out.println("Thank You");

                    System.exit(0);


                default:

                    System.out.println("Wrong Choice");

            }

        }

    }

}