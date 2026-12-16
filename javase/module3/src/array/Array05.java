package array;
import java.util.Scanner;

public class Array05 {
public static void main(String[] args){
int[] arr = {1,2,3,4,5,6,7,8,9,10};
Scanner sc = new Scanner(System.in);
System.out.println("请输入一个整数");
int data = sc.nextInt();
int flag = 0;
for(int i = 0; i < arr.length; i++){
    if(data == arr[i])
    {
        System.out.println("索引是" + i);
        flag = 1;
        break;
    }

}
if(flag == 0){
    System.out.println("没有找到");
}
sc.close();
}
}
