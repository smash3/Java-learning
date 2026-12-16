package array;
//数组扩容（有类似指针的知识）
public class Array06 {
public static void main(String[] args){
    int[] oldArr = {1,2,3,4,5};
    System.out.println(oldArr.length);
    int[] newArr = new int[10];
    for(int i = 0; i < oldArr.length; i++){
        newArr[i] = oldArr[i];
    }
    oldArr = newArr;
    for(int i = 0; i < oldArr.length; i++){
        System.out.print(oldArr[i] + " ");
    }
    System.out.println();
    System.out.println(oldArr.length);
}
}
