package learn.inventory_management_system;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InventoryManagerTest {

    private InventoryManager manager;

    @BeforeEach
    void setUp() {
        manager = new InventoryManager();
    }

    @Test
    void testAddProduct() {

        manager.addProduct(
                "B001",
                "Java Programming",
                "BOOK",
                29.99,
                10
        );

        Product product = manager.getProduct("B001");

        assertNotNull(product);
        assertEquals(10, product.getQuantity());
    }

    @Test
    void testAddInvalidProduct() {

        manager.addProduct(
                "B001",
                "Cheap Book",
                "BOOK",
                4.99,
                10
        );

        assertNull(manager.getProduct("B001"));
    }

    @Test
    void testSellProduct() {

        manager.addProduct(
                "B001",
                "Java Programming",
                "BOOK",
                30.00,
                10
        );

        manager.sellProduct("B001", 3, "NONE");

        Product product = manager.getProduct("B001");

        assertEquals(7, product.getQuantity());
    }

    @Test
    void testSellInsufficientStock() {

        manager.addProduct(
                "B001",
                "Java Programming",
                "BOOK",
                30.00,
                5
        );

        manager.sellProduct("B001", 10, "NONE");

        Product product = manager.getProduct("B001");

        assertEquals(5, product.getQuantity());
    }

    @Test
    void testAddStock() {

        manager.addProduct(
                "B001",
                "Java Programming",
                "BOOK",
                30.00,
                10
        );

        manager.addStock("B001", 5);

        Product product = manager.getProduct("B001");

        assertEquals(15, product.getQuantity());
    }

    @Test
    void testInventoryValue() {

        manager.addProduct(
                "B001",
                "Book",
                "BOOK",
                10.0,
                5
        );

        manager.addProduct(
                "E001",
                "Mouse",
                "ELECTRONICS",
                20.0,
                2
        );

        assertEquals(
                90.0,
                manager.getInventoryValue()
        );
    }

    @Test
    void testLowStockProducts() {

        manager.addProduct(
                "B001",
                "Book",
                "BOOK",
                10,
                3
        );

        manager.addProduct(
                "E001",
                "Mouse",
                "ELECTRONICS",
                20,
                10
        );

        List<Product> lowStock =
                manager.getLowStockProducts(5);

        assertEquals(1, lowStock.size());
        assertEquals("B001", lowStock.get(0).getId());
    }

    @Test
    void testCompleteWorkflow() {

        manager.addProduct(
                "B001",
                "Java Programming",
                "BOOK",
                30,
                10
        );

        manager.sellProduct(
                "B001",
                4,
                "NONE"
        );

        manager.addStock(
                "B001",
                6
        );

        Product product =
                manager.getProduct("B001");

        assertEquals(12, product.getQuantity());
    }
}