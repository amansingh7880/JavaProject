package arraydemo;

import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int rem,sum=0,temp;
        System.out.println("Enter the number");
        int num=sc.nextInt();
        temp=num;
        while (num>0){
            rem=num%10;
            sum=sum*10+rem;
            num=num/10;
        }
        if(sum==temp){
            System.out.println("Number is palindrome "+sum);
        }
        else {
            System.out.println("Number is not palindrome "+sum);
        }
    }
}
