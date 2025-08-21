package Abs_lab02;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program {

    static Product[] products;
    private static int numOfProduct;


    static final int ADD = 1;
    static final int DISPLAY = 2;
    static final int FIND = 3;
    static final int EXIT = 0;

    public Program() {
        products = new Product[100];
        numOfProduct = 0;
    }


    static boolean isInterger(String l) {
        return l.matches("\\d+");
    }


    static boolean isIdDuplicate(String id) {
        int t = Integer.parseInt(id);
        for (int i = 0; i < numOfProduct; i++) {
            if (products[i].id == t) {
                return true;
            }

        }
        return false;
    }


    public static boolean isNull(String s) {
        return s == null || s.trim().isEmpty();
    }


    public void addProduct(Product product) {
        if (numOfProduct < 100) {
            products[numOfProduct++] = product;
            System.out.println("Product added successfully");
        } else {
            System.out.println("Product list is full");
        }
    }

    static boolean isNumber(String m) {
        return m.matches("\\d+(\\.\\d+)?");
    }

    public void displayProducts() {
        if (numOfProduct == 0) {
            System.out.println("No products to display");
            return;
        }
        for (int i = 0; i < numOfProduct; i++) {
            System.out.println(products[i]);
        }
    }

    public Product findProduct(int id) {
        for (int i = 0; i < numOfProduct; i++) {
            if (products[i].getId() == id) {
                return products[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Program p = new Program();
        Scanner scanner = new Scanner(System.in);
        byte choice;

        do {

            System.out.println(ADD + ". Add Product");
            System.out.println(DISPLAY + ". Display Products");
            System.out.println(FIND + ". Find Product");
            System.out.println(EXIT + ". Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextByte();
            scanner.nextLine();

            switch (choice) {
                case ADD:
                    System.out.println("Choose type: 1. Electronics | 2. Clothing");
                    int type = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Enter ID: ");
                    String ID = scanner.nextLine();
                    while (isNull(ID) || !isInterger(ID) || isIdDuplicate(ID)) {
                        System.out.println("ID is empty, is not a number or already existed. Enter ID again: ");
                        ID = scanner.nextLine();
                    }
                    int id = Integer.parseInt(ID);

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    while (isNull(name)) {
                        System.out.println("Name is empty. Enter name again");
                        name = scanner.nextLine();
                    }


                    System.out.println("Enter price: ");
                    String pr = scanner.nextLine();
                    while (isNull(pr) || !isNumber(pr)) {
                        System.out.println("Price is empty or is not a number. Enter price again: ");
                        pr = scanner.nextLine();
                    }
                    float price = Float.parseFloat(pr);


                    if (type == 1) {
                        System.out.print("Enter Brand: ");
                        String brand = scanner.nextLine();
                        while (isNull(brand)) {
                            System.out.println("Brand is empty. Try enter brand again");
                            brand = scanner.nextLine();
                        }
                        p.addProduct(new Electronics(id, name, price, brand));
                    } else {
                        System.out.print("Enter Size: ");
                        String size = scanner.nextLine();
                        while (isNull(size)) {
                            System.out.println("Size is empty. Try enter size again");
                            size = scanner.nextLine();
                        }
                        p.addProduct(new Clothing(id, name, price, size));
                    }
                    break;

                case DISPLAY:
                    p.displayProducts();
                    break;

                case FIND:
                    System.out.print("Enter Product ID to find: ");
                    int findId = scanner.nextInt();

                    Product found = p.findProduct(findId);
                    if (found != null) {
                        System.out.println("Found: " + found);
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case EXIT:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != EXIT);

        scanner.close();
    }
}
