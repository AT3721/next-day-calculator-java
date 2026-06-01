package src;


public class NextDayCalculator {
    public static String firstDay(String dateString) {

        // Get Date
        String[] parts = dateString.split("/");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        // Logic LeapYear and 30/31-day months
        boolean isLeapYear = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
        boolean have31Days = switch (month) {
            case 4, 6, 9, 11 -> false;
            default -> true;
        };

        int maxDays = switch (month) {
            case 4, 6, 9, 11 -> 30;
            case 2 -> isLeapYear ? 29 : 28;
            default -> 31;
        };

        // Logic +day/month/year

        if (day == maxDays) {
            day = 1;
            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        } else {
            day++;
        }

        return String.format("%02d/%02d/%04d", day, month, year);
    }
}
