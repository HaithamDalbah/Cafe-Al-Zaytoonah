package cafe;

import java.util.ArrayList;
import java.util.Locale;

class CafeData {
    static class Item {
        String name, category;
        double price;
        Item(String name, String category, double price) {
            this.name = name; this.category = category; this.price = price;
        }
        String display() { return name + " (" + money(price) + " JOD)"; }
    }

    static ArrayList<Item> menu = new ArrayList<>();
    static String item = "Turkish Coffee (2.00 JOD)";
    static int quantity = 2;
    static String customer = "Omar", table = "Table 4", notes = "Medium sugar, extra hot";
    static String status = "Preparing";
    static {
        menu.add(new Item("Turkish Coffee", "Hot Drinks", 2.0));
        menu.add(new Item("Iced Latte", "Cold Drinks", 3.0));
        menu.add(new Item("Za'atar Croissant", "Food", 1.5));
        menu.add(new Item("Mint Lemonade", "Cold Drinks", 2.25));
    }

    static String money(double n) { return String.format(Locale.US, "%.2f", n); }
    static Item find(String display) {
        for (Item i : menu) if (i.display().equals(display)) return i;
        return null;
    }
    static Item findName(String name) {
        for (Item i : menu) if (i.name.equalsIgnoreCase(name)) return i;
        return null;
    }
}
