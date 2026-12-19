
/*1.Six-Month Electricity Average and Peak-Month Audit
Scenario:
Homeowner Ananya reviews 6 months of electricity units: [180, 220, 195, 310, 275, 200]. She
wants to print the 6 month average usage, identify which month number (1-based) hit the
        highest usage, and count how many months went above the average.
Compute total and average in the first pass, then count months strictly exceeding average in the
second pass.
        1. Average & Peak: Track total sum and peak 1-based month number.
2. Above-Average Count: Count all months strictly greater than the 6-month average.
Problem Requirement
Compute the average, peak 1-based month, and count of above-average months from 6
readings.
        Sample Input
Monthly Units (Months 1-6): [180, 220, 195, 310, 275, 200]
Sample Output
6-Month Average : 230.00 units
Peak Month : Month 4 (310 units)
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.*/
public class Main {
    public static void main(String[] args) {
        int[] arr = {180, 220, 195, 310, 275, 200};
        int avg =0;
        int sum =0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        avg = sum/arr.length;
        System.out.println(avg);
        for(int i=0;i<arr.length;i++){
            if(arr[i]>avg){
                System.out.println("Month is "+(i+1));
            }
        }
    }
}