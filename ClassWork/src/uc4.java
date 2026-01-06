
public class uc4 {
    static class CharacterPatternMap {
        private final char character;

        private final String[] pattern;
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }
        public char getCharacter() {
            return character;
        }
        public String[] getPattern() {
            return pattern;
        }
    }

    public static String[] buildBanner(CharacterPatternMap[] characters) {

        int height = characters[0].getPattern().length;
        String[] banner = new String[height];

        for (int i = 0; i < height; i++) {
            String line = "";
            for (CharacterPatternMap c : characters) {
                line += c.getPattern()[i] + "   ";
            }
            banner[i] = line.trim();
        }

        return banner;
    }

    public static void printBanner(String[] banner) {
        for (String line : banner) {
            System.out.println(line);
        }
    }
    public static void main(String[] args) {

        CharacterPatternMap O = new CharacterPatternMap('O', new String[]{
                "  *****  ",
                " *       *",
                "*         *",
                "*         *",
                "*         *",
                " *       *",
                "  *****  "
        });

        CharacterPatternMap P = new CharacterPatternMap('P', new String[]{
                " ******  ",
                " *      *",
                " *      *",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        });

        CharacterPatternMap S = new CharacterPatternMap('S', new String[]{
                "  *****  ",
                " *       ",
                " *       ",
                "  *****  ",
                "        *",
                "        *",
                "  *****  "
        });
        CharacterPatternMap[] bannerChars = {O, O, P, S};
        String[] banner = buildBanner(bannerChars);
        printBanner(banner);
    }
}
