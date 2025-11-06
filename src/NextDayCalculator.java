public class NextDayCalculator {
    public static String getNextDay(int day, int month, int year) {
        
        int maxDayOfMonth = getDaysInMonth(month, year);

        if (day < maxDayOfMonth) {
            day++;
        }
        else {
            day = 1;
            if (month == 12) {
                month = 1;
                year++;
            }
            else {
                month++;
            }
        }
        
        return day + "/" + month + "/" + year;
    }
    private static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;

            default:
                throw new IllegalArgumentException("Tháng không hợp lệ: " + month);
        }
    }
    private static boolean isLeapYear(int year) {
        boolean isDivisibleBy4 = (year % 4 == 0);
        boolean isDivisibleBy100 = (year % 100 == 0);
        boolean isDivisibleBy400 = (year % 400 == 0);

        return (isDivisibleBy4 && !isDivisibleBy100) || isDivisibleBy400;
    }
}