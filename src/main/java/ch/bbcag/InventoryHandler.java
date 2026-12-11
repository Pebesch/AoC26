package ch.bbcag;

import java.util.HashMap;
import java.util.Map;

public class InventoryHandler {
    private Map<Integer, Integer> idMap;
    private FileParser parser;

    public InventoryHandler(FileParser parser) {
        this.idMap = new HashMap<>();
        this.parser = parser;
    }

    public int getProductOfMostUsedIds() {
        countIds();
        return this.idMap.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .limit(3)
                .reduce(1, (a, b) -> a * b);
    }

    private void countIds() {
        for(int instruction : parser.parseInstructions()) {
            idMap.merge(instruction, 1, Integer::sum);
        }
    }
}
