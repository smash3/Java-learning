package array;
import java.util.Random;

public class Array04 {
public static void main(String[] args){
Random random = new Random();
int[] arr = new int[10];
System.out.print("[");
for(int  i = 0; i < arr.length; i++){
    arr[i] = random.nextInt(101);
    if(i != arr.length - 1)
    System.out.print(arr[i] + ",");
    else System.out.print(arr[i]);
}
System.out.println("]");
}
}
