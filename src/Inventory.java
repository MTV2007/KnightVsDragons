import java.util.ArrayList;
import java.util.Arrays;


public class Inventory {

    public static ArrayList<String> heroInventory = new ArrayList<>(Arrays.asList("Rebellion"));

    public static void main(String[] args) {
        for (int i = 0; i < heroInventory.size(); i++) {
            System.out.println(heroInventory.get(i));
        }
    }
}

