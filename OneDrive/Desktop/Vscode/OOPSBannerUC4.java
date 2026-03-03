public class OOPSBannerUC4 {

    public static void main(String[] args) {

        // Store all 7 lines in an array
        String[] banner = {

            "  *****    *****   ********  *****  ",
            " *     *  *     *  *      * *     * ",
            "*       **       * *      **       *",
            "*       **       * ******** *       ",
            "*       **       * *        *****   ",
            " *     *  *     *  *              * ",
            "  *****    *****   *        *****   "
        };

        // Loop to print the banner
        for (int i = 0; i < banner.length; i++) {
            System.out.println(banner[i]);
        }
    }
}