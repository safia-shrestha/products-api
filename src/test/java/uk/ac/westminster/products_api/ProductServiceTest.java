package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.repository.ProductRepository;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private final Product ebook =
            new DigitalProduct(1L,"E-book",9.99,"/dl/1",4.2);
    private final Product monitor =
            new PhysicalProduct(2L,"Monitor",249.99,5.4,"60x40");

    @Test
    void shouldReturnAllProducts(){
//        Arrange
        when(repository.findAll()).thenReturn(List.of(ebook,monitor));

//        Act
        List<Product> result = service.getAllProducts();

//        Assert
        assertEquals(2,result.size());
        assertEquals("E-book",result.get(0).getName());
    }

    @Test
    void shouldReturnProductById(){
//        arrange : telling the fake repository what to return when asked for ID 1L
        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

//        act: calling the real ProductService method with ID 1L
        Product result = service.getProductById(1L);

//        assert : check that the returned product has the expected name and price
        assertEquals("E-book",result.getName());
        assertEquals(9.99,result.getPrice(),0.001);

    }
    @Test
    void shouldThrowExceptionWhenProductNotFound(){
//        arrangeing
        when(repository.findById(99L)).thenReturn(Optional.empty());

//        act and assert
        assertThrows(ProductNotFoundException.class,
                ()-> service.getProductById(99L));
    }

    @Test
    void shouldSaveNewProduct() {
        // Arrange
        Product notes = new DigitalProduct(null, "Course Note", 4.99, "/dl/2", 1.1);
        when(repository.save(notes)).thenReturn(notes);

        // Act
        Product result = service.addProduct(notes);

        // Assert
        verify(repository).save(notes);
        assertEquals("Course Note", result.getName());
    }

    @Test
    void shouldNotDeleteWhenProductMissing(){
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,()->service.deleteProduct(99L));

        verify(repository, never()).delete(any());

    }

}