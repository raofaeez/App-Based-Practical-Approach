import java.util.HashMap;
import java.util.Map;

public class uc5 {
    public static Map<Character, String[]> buildBannerMap() {

        Map<Character, String[]> map = new HashMap<>();

        // Letter O
        map.put('O', new String[]{
                "  *****  ",
                " *       *",
                "*         *",
                "*         *",
                "*         *",
                " *       *",
                "  *****  "
        });

        // Letter P
        map.put('P', new String[]{
                " ******  ",
                " *      *",
                " *      *",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        });

        // Letter S
        map.put('S', new String[]{
                "  ****** ",
                " *       ",
                " *       ",
                "  *****  ",
                "       * ",
                "       * ",
                " ******  "
        });

        return map;
    }

    // Utility method to render banner
    public static void printBanner(String word, Map<Character, String[]> map) {

        int rows = map.get(word.charAt(0)).length;

        // Outer loop → rows
        for (int i = 0; i < rows; i++) {
            String[] line = new String[word.length()];

            // Inner loop → characters
            for (int j=0;j<word.length();j++) {
                char c = word.charAt(j);
                line[j] = map.get(c)[i];
            }
            System.out.println(String.join(" ", line));
        }
    }

    // Main method
    public static void main(String[] args) {

        // Build character pattern collection
        Map<Character, String[]> bannerMap = buildBannerMap();

        // Word to print as star banner
        String word = "OOPS";

        // Display banner
        printBanner(word, bannerMap);
    }
}
