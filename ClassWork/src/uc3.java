public class uc3 {
    public static void main(String[] args) {
        String[]o=getOPattern();
        String[]p=getPPattern();
        String[]s=getSPattern();

        String[] banner = new String[7];


        for (int i = 0; i < 7; i++) {
            banner[i] = p[i] + "   " + o[i] + "   " + s[i];
        }

        for (String line : banner) {
            System.out.println(line);
        }
    }
    public static String[]  getOPattern(){
        String[] O = {
                "  *****  ",
                " *       *",
                "*         *",
                "*         *",
                "*         *",
                " *       *",
                "  *****  "
        };
        return O;
    }
    public static String[] getPPattern(){
        String[] P = {
                " ******  ",
                " *      *",
                " *      *",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        };
        return P;
    }
    public static String[]getSPattern(){
        String[] S = {
                "  *****  ",
                " *       ",
                " *       ",
                "  *****  ",
                "        *",
                "        *",
                "  *****  "
        };
        return S;
    }
}
