public class Colors {
    public static final String RESET   = "\u001B[0m";
    public static final String BOLD    = "\u001B[1m";
    public static final String DARK    = "\u001B[90m";

    public static final String RED     = "\u001B[91m";
    public static final String GREEN   = "\u001B[92m";
    public static final String YELLOW  = "\u001B[93m";
    public static final String BLUE    = "\u001B[94m";
    public static final String MAGENTA = "\u001B[95m";
    public static final String CYAN    = "\u001B[96m";
    public static final String WHITE   = "\u001B[97m";
    public static final String ORANGE  = "\u001B[38;5;208m";

    public static void line(char c, int len) {
        System.out.println(DARK + String.valueOf(c).repeat(len) + RESET);
    }

    public static void header(String text) {
        int pad = (50 - text.length()) / 2;
        System.out.println();
        line('═', 50);
        System.out.println(" ".repeat(Math.max(0, pad)) + BOLD + WHITE + text + RESET);
        line('═', 50);
    }
}
