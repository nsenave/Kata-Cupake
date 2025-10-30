package fr.nsenave.cupcake;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CupcakeTest {

    @Test
    @DisplayName("About name function or method")
    void nameFunction() {
        assertEquals("Cupcake", new Cupcake().name());
        assertEquals("Cookie", new Cookie().name());
        assertEquals("Cupcake with chocolate", new Chocolate(new Cupcake()).name());
        assertEquals("Cookie with chocolate", new Chocolate(new Cookie()).name());
        assertEquals("Cookie with chocolate and nuts", new Nuts(new Chocolate(new Cookie())).name());
        assertEquals("Cookie with nuts and chocolate", new Chocolate(new Nuts(new Cookie())).name());
    }

    @Test
    @DisplayName("About price function or method")
    void priceFunction() {
        assertEquals(1d, new Cupcake().price());
        assertEquals(2d, new Cookie().price());
        assertEquals(1.1, new Chocolate(new Cupcake()).price());
        assertEquals(2.1, new Chocolate(new Cookie()).price());
        assertEquals(2.2, new Nuts(new Cookie()).price());
    }

}
