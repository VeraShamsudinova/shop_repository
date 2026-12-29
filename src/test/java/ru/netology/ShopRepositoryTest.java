package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ShopRepositoryTest {

    ShopRepository repository = new ShopRepository();

    Product product1 = new Product(1, "Телефон", 50_000);
    Product product2 = new Product(2, "Ноутбук", 80_000);
    Product product3 = new Product(3, "Наушники", 5_000);

    @Test
    void shouldFindAllWhenEmpty() {
        Product[] expected = {};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldAddOneProduct() {
        repository.add(product1);

        Product[] expected = {product1};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldAddSeveralProducts() {
        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        Product[] expected = {product1, product2, product3};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindFirstProductById() {
        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        Product actual = repository.findById(1);

        Assertions.assertEquals(product1, actual);
    }

    @Test
    void shouldFindMiddleProductById() {
        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        Product actual = repository.findById(2);

        Assertions.assertEquals(product2, actual);
    }

    @Test
    void shouldFindLastProductById() {
        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        Product actual = repository.findById(3);

        Assertions.assertEquals(product3, actual);
    }

    @Test
    void shouldNotFindNonExistingProduct() {
        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        Product actual = repository.findById(99);

        Assertions.assertNull(actual);
    }

    @Test
    void shouldNotFindProductWhenEmpty() {
        Product actual = repository.findById(1);

        Assertions.assertNull(actual);
    }

    @Test
    void shouldRemoveFirstProduct() {
        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        repository.removeById(1);

        Product[] expected = {product2, product3};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldRemoveMiddleProduct() {
        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        repository.removeById(2);

        Product[] expected = {product1, product3};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldRemoveLastProduct() {
        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        repository.removeById(3);

        Product[] expected = {product1, product2};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldRemoveOnlyProduct() {
        repository.add(product1);

        repository.removeById(1);

        Product[] expected = {};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        Assertions.assertThrows(
                NotFoundException.class,
                () -> repository.removeById(99)
        );
    }

    @Test
    void shouldThrowExceptionWhenRepositoryIsEmpty() {
        Assertions.assertThrows(
                NotFoundException.class,
                () -> repository.removeById(1)
        );
    }

    @Test
    void shouldThrowExceptionWhenRemovingProductTwice() {
        repository.add(product1);
        repository.removeById(1);

        Assertions.assertThrows(
                NotFoundException.class,
                () -> repository.removeById(1)
        );
    }

    @Test
    void shouldReturnCorrectExceptionMessage() {
        repository.add(product1);

        NotFoundException exception = Assertions.assertThrows(
                NotFoundException.class,
                () -> repository.removeById(99)
        );

        String expected = "Element with id: 99 not found";
        String actual = exception.getMessage();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldNotChangeProductsAfterFailedRemoval() {
        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        Assertions.assertThrows(
                NotFoundException.class,
                () -> repository.removeById(99)
        );

        Product[] expected = {product1, product2, product3};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void shouldProtectInternalArray() {
        repository.add(product1);
        repository.add(product2);

        Product[] products = repository.findAll();
        products[0] = product3;

        Product[] expected = {product1, product2};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }
}
