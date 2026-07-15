package arraydemo;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int result=0,rem;
        int num=sc.nextInt();
        int temp=num;
        while (num>0){
            rem=num%10;
            result= (int) (result+Math.pow(rem,3));
            num=num/10;
        }
        if(result==temp){
            System.out.println("Number is armstrong");
        }
        else {
            System.out.println("Number is not armstrong");
        }
    }
}
