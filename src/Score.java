public class Score {
    public static void main(String[] args) {

        int m1 = Integer.parseInt(args[0]);
        int m2 = Integer.parseInt(args[1]);
        int m3 = Integer.parseInt(args[2]);

        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10.0;

        String result;

        if (m1 < 40 || m2 < 40 || m3 < 40) {
            result = "Fail";
        }
        else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            result = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            result = "First Division";
        }
        else if (score >= 4.0) {
            result = "Pass";
        }
        else {
            result = "Fail";
        }

        System.out.printf("Percentage : %.2f%%\n", percentage);
        System.out.printf("Score : %.2f\n", score);
        System.out.println("Standing : " + result);
    }
}