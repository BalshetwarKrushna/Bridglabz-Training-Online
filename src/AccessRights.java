public class AccessRights {
    public static void main(String[] args) {

        int code = Integer.parseInt(args[0]);
        if(code>7){
            System.out.println("Not Valid");
        }
        if ((code & 1) != 0) {
            System.out.println("View : Yes");
        } else {
            System.out.println("View : No");
        }

        if ((code & 2) != 0) {
            System.out.println("Edit : Yes");
        } else {
            System.out.println("Edit : No");
        }

        if ((code & 4) != 0) {
            System.out.println("Delete : Yes");
        } else {
            System.out.println("Delete : No");
        }
    }
}
