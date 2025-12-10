package leap;

/**
*
*/

public final class LeapYear {
    /**
     *
     */
    private int year;

    /**
     *
     * @param nYear
     */

    public LeapYear(final int nYear) {
        this.year = nYear;
    }

    /**
     *
     * @return true if is a leap year
     */
    public boolean isLeapYear() {
        final int fourHundred = 400;
        final int oneHundred = 100;
        final int four = 4;

        if (this.year % fourHundred == 0) {
            return true;
        } else if (this.year % oneHundred == 0) {
            return false;
        } else if (this.year % four == 0) {
            return true;
        }
        return false;
    }

    /**
     *
     * @param args
     */
    public static void main(final String... args) {
        final int year1 = 2001;
        final int year2 = 1900;
        final int year3 = 2016;
        final int year4 = 2017;

        LeapYear testYear1 = new LeapYear(year1);
        System.out.println(testYear1.isLeapYear());

        LeapYear testYear2 = new LeapYear(year2);
        System.out.println(testYear2.isLeapYear());

        LeapYear testYear3 = new LeapYear(year3);
        System.out.println(testYear3.isLeapYear());

        LeapYear testYear4 = new LeapYear(year4);
        System.out.println(testYear4.isLeapYear());
    }

}
