public class Main8 {
    public static void main(String[] args) {

        int day = Integer.parseInt(args[0]);
        int month = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        int daysInMonth;

        // Find number of days in the month
        if (month == 2) {

            if (year % 400 == 0 ||
                    (year % 4 == 0 && year % 100 != 0)) {
                daysInMonth = 29;
            }
            else {
                daysInMonth = 28;
            }
        }
        else if (month == 4 || month == 6 ||
                month == 9 || month == 11) {
            daysInMonth = 30;
        }
        else {
            daysInMonth = 31;
        }

        // Increase day
        day++;

        // Check month rollover
        if (day > daysInMonth) {
            day = 1;
            month++;
        }

        // Check year rollover
        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n",
                day, month, year);
    }
}