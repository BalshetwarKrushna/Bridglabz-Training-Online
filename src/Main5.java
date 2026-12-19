


//5. Parcel Conveyor Missing Sequence Number Spotter
//Scenario
//        At DispatchHub, numbered box seals should run consecutively from 1 through 6 ([1, 2, 4, 5, 6]),
//yet one seal slipped off the line during sorting. Rather than checking every pair slowly, compute
//the expected sum of 1..6 and subtract the actual sum of the scanned seals.
//Print the exact missing seal number immediately.
//1. Expected Sum: Compute N * (N + 1) / 2 where N = length + 1.
//2. Missing Seal: Expected sum minus actual scanned sum.
//Problem Requirement
//Find the single missing number from a consecutive 1..N sequence.
//Sample Input
//Scanned Seals (from 1 to 6): [1, 2, 4, 5, 6]
//Sample Output
//Missing Seal Number: 3
public class Main5 {




        public static void main(String[] args) {


            int[] arr = {1, 2, 4, 5, 6};

            int n = arr.length + 1;

            int expectedSum = n * (n + 1) / 2;
            int actualSum = 0;

            for (int i = 0; i < arr.length; i++) {
                actualSum += arr[i];
            }

            int missing = expectedSum - actualSum;

            System.out.println("Missing Seal Number: " + missing);



    }
}

