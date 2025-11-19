package myPackage;

import java.util.Scanner;

public class MyJava {
    public static void main (String[] args){
        String myWord = "Hola";
        int myNumber = 1;
        char myChar = '%';
        double myDouble = 5.5555;
        int[] myArrayInt = {1,2,3};
        int[] arrayInt = new int[5];
        String[] fruits = {"Apple","Banana","Orange"};
        String str1 = "Hello";
        //String str2 = "Hello";
        String str3 = new String("Hello");
        System.out.println(myWord);
        System.out.println(myNumber);
        System.out.println(myChar);
        System.out.println(myDouble);
        System.out.println(str1 == str3);
        System.out.println(str1.equals(str3));
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        System.out.println(input);

        for(int i=0; i<myArrayInt.length; i++){
            System.out.println(myArrayInt[i]);
            }

        for(int i=0;i<arrayInt.length;i++){
            arrayInt[i] = i;
            System.out.println(arrayInt[i]);
        }

        for (String fruit: fruits){
            System.out.println(fruit);
        }

    }
}
