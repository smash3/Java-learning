package guessnumber;
import java.util.Scanner;
import java.util.Random;

public class guessnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int target = random.nextInt(100) + 1; // Generate a random number between 1 and 100

        while (true) {
            System.out.println("请你猜一个数字");
            int guess = sc.nextInt();
            if(guess<target){
                System.out.println("你猜的数字小了");
            }else if(guess>target){
                System.out.println("你猜的数字大了");
            }else{
                System.out.println("恭喜你猜对了");
                break;
                }
        }
            sc.close();
            System.out.println("游戏结束");
    }
}

