package ch.bbcag;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        FileParserImpl parser = new FileParserImpl("instructions.txt");
        InventoryHandler inventory = new InventoryHandler(parser);
        System.out.println(inventory.getProductOfMostUsedIds());
    }
}
