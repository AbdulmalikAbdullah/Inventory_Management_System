package learn.inventory_management_system;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductFactoryTest {

    @Test
    void testCreateValidBook() {

        Product product = ProductFactory.createProduct(

                "B001",
                "Java Programming",
                "BOOK",
                29.99,
                10
        );

        assertNotNull(product);
        assertEquals("B001", product.getId());
        assertEquals("Java Programming", product.getName());
        assertEquals("BOOK", product.getType());
        assertEquals(29.99, product.getPrice());
        assertEquals(10, product.getQuantity());
    }

    @Test
    void testCreateValidElectronics() {

        Product product = ProductFactory.createProduct(

                "E001",
                "Laptop",
                "ELECTRONICS",
                999.99,
                5
        );

        assertNotNull(product);
        assertEquals("E001", product.getId());
        assertEquals("Laptop", product.getName());
        assertEquals("ELECTRONICS", product.getType());
        assertEquals(999.99, product.getPrice());
        assertEquals(5, product.getQuantity());
    }

    @Test
    void testBookMinimumPriceValidation() {

        assertThrows(
                IllegalArgumentException.class,
                () -> ProductFactory.createProduct(

                        "B001",
                        "Cheap Book",
                        "BOOK",
                        4.99,
                        10
                )
        );
    }

    @Test
    void testElectronicsMinimumPriceValidation() {

        assertThrows(
                IllegalArgumentException.class,
                () -> ProductFactory.createProduct(

                        "E001",
                        "Cheap Device",
                        "ELECTRONICS",
                        9.99,
                        5
                )
        );
    }

    @Test
    void testInvalidProductType() {

        assertThrows(
                IllegalArgumentException.class,
                () -> ProductFactory.createProduct(

                        "F001",
                        "Apple",
                        "FOOD",
                        5.00,
                        10
                )
        );
    }

    @Test
    void testBoundaryConditions() {

        Product book = ProductFactory.createProduct(

                "B001",

                "Boundary Book",
                "BOOK",
                5.00,
                10
        );

        Product electronics = ProductFactory.createProduct(

                "E001",

                "Boundary Device",
                "ELECTRONICS",
                10.00,
                5
        );

        assertNotNull(book);
        assertNotNull(electronics);
    }
}