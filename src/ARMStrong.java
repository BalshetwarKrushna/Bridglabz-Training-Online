
public class ARMStrong {
    public static void main(String[] args) {

        int num = Integer.parseInt(args[0]);
          int copynum = num;
        int original = num;
          int digit=0;
         while(copynum>0){
             copynum=copynum/10;
             digit++;
         }
         int sum =0;
         while(num>0){
             int rem = num%10;
             sum= (int) (sum+Math.pow(rem,digit));
             num=num/10;
         }
         if(sum==original){
             System.out.println("Armstrong Number");
         }
         else{
             System.out.println("not Armstrong number");
         }
    }
}
