public class Main10 {
    public static void main(String[] args) {
        int score = Integer.parseInt(args[0]);
        int income = Integer.parseInt(args[1]);
        int debt = Integer.parseInt(args[2]);

        if(score<600){
            System.out.println("loan is Rejected;");
        }
        else if((score<750 && debt<=35)&& income>=400000){
            System.out.println("loan is approved");
        }
    else if(score>=750 && debt<=40){
        System.out.println("loan is approved");
        }else{
        System.out.println("required manual review");
        }

    }
}
