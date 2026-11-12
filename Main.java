import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Main {
    boolean WhileGameLoop = true;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> x = parse_faction_ships("hello");
    }

    private static ArrayList<String> parse_faction_ships(String ship_list) {
        Scanner s = new Scanner(System.in).useDelimiter("\\s*__\\s*");
        return new ArrayList<String>();
    }
}
