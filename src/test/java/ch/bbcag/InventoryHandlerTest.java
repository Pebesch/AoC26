package ch.bbcag;

import ch.bbcag.day1.FileParser;
import ch.bbcag.day1.InventoryHandler;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class InventoryHandlerTest {

    private FileParser getInstructions() {
        return new FileParser() {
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
    }

    @Test
    void testGetProductOfMostUsedIds() {
        var parser = getInstructions();
        var handler = new InventoryHandler(parser);
        assertEquals(186276, handler.getProductOfExtremelyUsedIds(Map.Entry.<Integer, Integer>comparingByValue().reversed()));
    }

    @Test
    void testGetProductOfLeastUsedIds() {
        var parser = getInstructions();
        var handler = new InventoryHandler(parser);
        assertEquals(193050, handler.getProductOfExtremelyUsedIds(Map.Entry.comparingByValue()));
    }
}