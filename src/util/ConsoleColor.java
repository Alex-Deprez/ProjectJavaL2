package util;

// TODO ask teacher for @SuppressWarnings("<token>)
/*
 * A class defining several constants to apply colors in the terminal
 */
public class ConsoleColor {
    
    /**
     * Reset
     */
    public static final String RESET = "\u001B[0m";  // Text color reset

    
    /**
     * Regular Colors
     */
    public static final String BLACK  = "\u001B[30m";
    public static final String RED    = "\u001B[31m";
    public static final String GREEN  = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE   = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN   = "\u001B[36m";
    public static final String WHITE  = "\u001B[37m";

    /**
     * Bold
     */
    public static final String BLACK_BOLD = "\033[1;30m";	// BLACK
    public static final String RED_BOLD = "\033[1;31m";		// RED
    public static final String GREEN_BOLD = "\033[1;32m";	// GREEN
    public static final String YELLOW_BOLD = "\033[1;33m";	// YELLOW
    public static final String BLUE_BOLD = "\033[1;34m";	// BLUE
    public static final String PURPLE_BOLD = "\033[1;35m";	// PURPLE
    public static final String CYAN_BOLD = "\033[1;36m";	// CYAN
    public static final String WHITE_BOLD = "\033[1;37m";	// WHITE

    /**
     * Underline
     */
    public static final String BLACK_UNDERLINED = "\033[4;30m";	// BLACK
    public static final String RED_UNDERLINED = "\033[4;31m";    	// RED
    public static final String GREEN_UNDERLINED = "\033[4;32m";  	// GREEN
    public static final String YELLOW_UNDERLINED = "\033[4;33m"; 	// YELLOW
    public static final String BLUE_UNDERLINED = "\033[4;34m";   	// BLUE
    public static final String PURPLE_UNDERLINED = "\033[4;35m"; 	// PURPLE
    public static final String CYAN_UNDERLINED = "\033[4;36m";   	// CYAN
    public static final String WHITE_UNDERLINED = "\033[4;37m";  	// WHITE

    /**
     * Background
     */
    public static final String BLACK_BG  = "\u001B[40m";
    public static final String RED_BG    = "\u001B[41m";
    public static final String GREEN_BG  = "\u001B[42m";
    public static final String YELLOW_BG = "\u001B[43m";
    public static final String BLUE_BG   = "\u001B[44m";
    public static final String PURPLE_BG = "\u001B[45m";
    public static final String CYAN_BG   = "\u001B[46m";
    public static final String WHITE_BG  = "\u001B[47m";

    /**
     * High Intensity
     */
    public static final String BLACK_BRIGHT  = "\u001B[90m";
    public static final String RED_BRIGHT    = "\u001B[91m";
    public static final String GREEN_BRIGHT  = "\u001B[92m";
    public static final String YELLOW_BRIGHT = "\u001B[93m";
    public static final String BLUE_BRIGHT   = "\u001B[94m";
    public static final String PURPLE_BRIGHT = "\u001B[95m";
    public static final String CYAN_BRIGHT   = "\u001B[96m";
    public static final String WHITE_BRIGHT  = "\u001B[97m";

    /**
     * Bold High Intensity
     */
    public static final String BLACK_BOLD_BRIGHT = "\033[1;90m"; 	// BLACK
    public static final String RED_BOLD_BRIGHT = "\033[1;91m";   	// RED
    public static final String GREEN_BOLD_BRIGHT = "\033[1;92m"; 	// GREEN
    public static final String YELLOW_BOLD_BRIGHT = "\033[1;93m";	// YELLOW
    public static final String BLUE_BOLD_BRIGHT = "\033[1;94m";  	// BLUE
    public static final String PURPLE_BOLD_BRIGHT = "\033[1;95m";	// PURPLE
    public static final String CYAN_BOLD_BRIGHT = "\033[1;96m";  	// CYAN
    public static final String WHITE_BOLD_BRIGHT = "\033[1;97m"; 	// WHITE

    /**
     * High Intensity backgrounds
     */
    public static final String BLACK_BG_BRIGHT  = "\u001B[100m";
    public static final String RED_BG_BRIGHT    = "\u001B[101m";
    public static final String GREEN_BG_BRIGHT  = "\u001B[102m";
    public static final String YELLOW_BG_BRIGHT = "\u001B[103m";
    public static final String BLUE_BG_BRIGHT   = "\u001B[104m";
    public static final String PURPLE_BG_BRIGHT = "\u001B[105m";
    public static final String CYAN_BG_BRIGHT   = "\u001B[106m";
    public static final String WHITE_BG_BRIGHT  = "\u001B[107m";


    public static final String[] FOREGROUNDS = {
        RED_BRIGHT,GREEN_BRIGHT,BLUE_BRIGHT,YELLOW_BRIGHT,
        PURPLE_BRIGHT,CYAN_BRIGHT,WHITE_BRIGHT ,BLACK_BRIGHT,
        BLACK,RED,GREEN,YELLOW,
        BLUE,PURPLE,CYAN,WHITE,

      };
    
}