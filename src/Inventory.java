import java.util.Arrays;

public class Inventory {
    public static void main(String[] args) {
        int arr [] = {0,14,0,28,9,0,35};
        int i=0;
        int j=0;
        while(j<arr.length){
            while(j<arr.length && arr[j]==0){
                j++;
            }
            if(i<j && j<arr.length){
                arr[i]=arr[j];
                arr[j]=0;
                i++;
            }

        }
        System.out.println(Arrays.toString(arr));
    }
}
