package ch.bbcag.day1;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class InventoryHandler {
    private final Map<Integer, Integer> idMap;
    private final FileParser<Integer> parser;

    public InventoryHandler(FileParser<Integer> parser) {
        this.idMap = new HashMap<>();
        this.parser = parser;
    }

    public int getProductOfExtremelyUsedIds(Comparator<? super Map.Entry<Integer, Integer>> comparator) {
        countIds();
        return this.idMap.entrySet().stream()
                .sorted(comparator)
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
