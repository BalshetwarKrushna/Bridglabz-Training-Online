import java.util.Scanner;

public class TrainArrival {
    public static void main(String[] args) {



        int hour = 22;
        int minute = 45;
        int duration = 195;

        int totalMinutes = hour * 60 + minute + duration;

        int days = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        System.out.printf("Arrival Time: %02d:%02d", arrivalHour, arrivalMinute);

        if (days == 1) {
            System.out.println(" (+1 day)");
        } else if (days > 1) {
            System.out.println(" (+" + days + " days)");
        }


    }
}