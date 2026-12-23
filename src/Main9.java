public class Main9 {
    public static void main(String[] args) {
        int hour = Integer.parseInt(args[0]);
        int minute = Integer.parseInt(args[1]);

        double hourAngle = (hour % 12) * 30 + minute * 0.5;

        double minuteAngle = minute * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Smaller Hand Angle: " + angle + " degrees");
    }
}
