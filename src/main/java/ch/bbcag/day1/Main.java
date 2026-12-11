package ch.bbcag.day1;

import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        FileParserImpl parser = new FileParserImpl("day1/instructions.txt");
        InventoryHandler inventory = new InventoryHandler(parser);
        System.out.println("Most: " + inventory.getProductOfExtremelyUsedIds(Map.Entry.<Integer, Integer>comparingByValue().reversed()));
        System.out.println("Least: " + inventory.getProductOfExtremelyUsedIds(Map.Entry.comparingByValue()));
    }
}
