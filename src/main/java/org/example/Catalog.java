package org.example;

import java.util.*;

import static org.example.IdGenerator.RandId;

public class Catalog  {

    HashSet<Product> products = new HashSet<>();

    public Set<Product> getProducts() {
        return new HashSet<>(products);
    }

    public Catalog() {
        this.products = new HashSet<>();
    }
    public boolean addProduct( String name ,double price){
        boolean isIn=products.stream().anyMatch(p->p.getName().equalsIgnoreCase(name));
        if (isIn){
            System.out.println("this item already is in the list "+name);
            return false;
        }else {
            products.add(new Product(name,price));
            return true;
        }
    }

    public  Product findById(int id){
        return products.stream().filter(P->P.getId()==id).findFirst().orElse(null);
    }
    public  void deleteProduct(int id){
        Product product = findById(id);
        if (product!=null){
            RandId.remove(product.getId());
            products.remove(product);
        }else{
            System.out.println("Product with id " + id + " not found");
        }
    }
    private  final Comparator<Product> BY_NAME=Comparator.comparing(Product::getName);

    public  void sortByName(){
        List<Product> productList= new ArrayList<>(products);

        Collections.sort(productList,BY_NAME);
        printAll(productList);
    }
    private  final Comparator<Product> BY_PRICE = Comparator.comparing(Product::getPrice);

    public  void sortByPrice(){
        List<Product> productList= new ArrayList<>(products);

        Collections.sort(productList,BY_PRICE);

        printAll(productList);
    }

    public  <T> void printAll(List<T>list){
        for (T l : list) {
            System.out.println(l);
        }
    }

    public  void showAllProducts(){
        products.forEach(System.out::println);
    }
}
