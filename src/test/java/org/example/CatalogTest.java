package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CatalogTest {

    private Catalog catalog;

    @BeforeEach
    void setUp() {
        // ცარიელი კატალოგი
        catalog = new Catalog();

        // პროდუქტის დამატება
        catalog.addProduct("milk", 5);
        catalog.addProduct("sugar", 3);
    }

    @Test
    void testAddProduct_unique() {
        // უნიკალური პროდუქტის დამატება
        boolean added = catalog.addProduct("bread", 2);
        assertTrue(added);

        // უკვე არსებული პროდუქტის დამატება
        boolean addedDuplicate = catalog.addProduct("milk", 5);
        assertFalse(addedDuplicate);
    }

    @Test
    void testFindById_existingProduct() {
        // ავიღოთ უკვე არსებული პროდუქტის ID
        Product milk = catalog.getProducts().stream()
                .filter(p -> p.getName().equalsIgnoreCase("milk"))
                .findFirst()
                .orElse(null);

        assertNotNull(milk);
        int milkId = milk.getId();

        // findById ფუნქციის შემოწმება
        Product found = catalog.findById(milkId);
        assertNotNull(found);
        assertEquals("milk", found.getName());
        assertEquals(5, found.getPrice());
    }

    @Test
    void testFindById_nonExistingProduct() {
        // ID რომელიც არ არსებობს
        Product p = catalog.findById(999999);
        assertNull(p);
    }

    @Test
    void testDeleteProduct_existing() {
        Product sugar = catalog.getProducts().stream()
                .filter(p -> p.getName().equalsIgnoreCase("sugar"))
                .findFirst()
                .orElse(null);

        assertNotNull(sugar);
        catalog.deleteProduct(sugar.getId());

        // უნდა აღარ იყოს კატალოგში
        Product deleted = catalog.findById(sugar.getId());
        assertNull(deleted);
    }

    @Test
    void testSortByNameAndPrice() {
        // უბრალოდ ამოწმებს რომ მეთოდები არ ისვრის Exception-ს
        catalog.sortByName();
        catalog.sortByPrice();
    }
}
