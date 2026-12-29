public class Recurrsionsum {
    public static void main(String[] args) {
        int arr [] = {4,6,2,35,6,1,3,6,8,7};

        int result = calculatesum(arr,0,0);
        System.out.println(result);
    }

    static int calculatesum(int [] arr , int sum ,int index){
        int n = arr.length;
        if(index<n){
            sum+=arr[index];
        }
        else if(index==n){
            return sum;
        }
        return calculatesum(arr,sum,index+1);
    }
}
