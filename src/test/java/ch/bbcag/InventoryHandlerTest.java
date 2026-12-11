package ch.bbcag;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InventoryHandlerTest {

    @Test
    void testGetProductOfMostUsedIds() {
        var parser = new FileParser() {
            @Override
            public List<Integer> parseInstructions() {
                return List.of(
                        57,
                        57,
                        55,
                        57,
                        76,
                        78,
                        57,
                        45,
                        43,
                        78,
                        43,
                        76,
                        43,
                        78,
                        57,
                        45,
                        57,
                        76,
                        43,
                        43,
                        76
                );
            }
        };

        var handler = new InventoryHandler(parser);
        assertEquals(186276, handler.getProductOfMostUsedIds());
    }
}