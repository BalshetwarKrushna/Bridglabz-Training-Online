public class BankDeposit {
    public static void main(String[] args) {

        int total = 0;
         int arr [] = {500,0,1200,99999,300};
        for (int i = 0; i < arr.length; i++) {

            int amount = arr[i];

            if (amount == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }

            if (amount == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }
            else{
                total+=arr[i];
            }

        }

        System.out.println("Audited Valid Total: Rs " + total);
    }
}