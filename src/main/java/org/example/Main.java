package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Catalog catalog = new Catalog(); // ცარიელი კატალოგი
        Scanner sc = new Scanner(System.in);

        boolean cancel = false;
        while (cancel == false) {
            askcon();
            String s = sc.nextLine(); // ვკითხულობთ y/n
            if (s.equals("y")) {
                ask();
                System.out.print("Enter command number: ");
                int i = sc.nextInt();
                sc.nextLine(); // buffer clean (ხაზის გადატანის სიმბოლო)

                if (i == 1) {
                    System.out.print("Enter item's name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter item's price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    catalog.addProduct(name, price);
                }
                else if (i == 2) {
                    System.out.print("Enter id to delete item: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    catalog.deleteProduct(id);
                }
                else if (i == 3) {
                    catalog.showAllProducts();
                }
                else if (i == 4) {
                    catalog.sortByName();
                }
                else if (i == 5) {
                    catalog.sortByPrice();
                }
                else {
                    System.out.println("wrong input");
                }
            } else if (s.equals("n")) {
                cancel = true;
            } else {
                System.out.println("wrong input");
            }
        }

        sc.close();
    }

    public static void askcon() {
        System.out.println("wanna continue? y/n");
    }

    public static void ask() {
        System.out.println("Choose command: ");
        System.out.println("1. add item");
        System.out.println("2. delete item");
        System.out.println("3. Show items");
        System.out.println("4. print sort by name");
        System.out.println("5. print sort by price");
    }
}
