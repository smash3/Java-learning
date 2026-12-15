package array;
import java.util.Random;

public class Array03 {
public static void main(String[] args){
    Random random = new Random();
    int[] arr = new int[10];
    for(int i=0;i<arr.length;i++){
        arr[i] = random.nextInt(100);
        System.out.print(arr[i] + " ");
    }
    System.out.println();
    int max = arr[0];
    for(int i=1;i<arr.length;i++){
        if(arr[i]>max){
            max = arr[i];
        }
    }
    System.out.println("数组中最大值为" + max);
}
}
