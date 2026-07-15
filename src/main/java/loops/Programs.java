package loops;

import java.util.Scanner;

public class Programs {
     public int riversDigit(int num){
         int rev=0;
         while (num>0){
            int rem=num%10;
            rev=rev*10+rem;
            num=num/10;
         }
         return rev;
     }
//count the digits
    public int countDigit(int num){
        int count=0;
        while(num>0){
            num=num/10;
            count++;
        }
        return count;
    }
 //check the number is palindrome
 public String checkPalindrome(int num){
     int digit = riversDigit(num);
     if(digit==num){
         return "Number is Palindrome";
     }
     else {
         return "Number is not Palindrome";
     }
 }
 //calculate the power
    public int calculatePower(int num){
        double pow = Math.pow(num, 3);
        return num;
    }
 //check the Armstrong number
 public String checkArmstrong(int num){
     int i = calculatePower(num);
     if(i==num){
         return "Number is Armstrong";
     }
     else {
         return "Number is not Armstrong";
     }
 }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the num");
        int num= sc.nextInt();
        Programs pr=new Programs();
        int digit = pr.riversDigit(num);
        System.out.println("Reverse Number :"+digit);
        int digitCount = pr.countDigit(num);
        System.out.println("Count Number :"+digitCount);
        String checked = pr.checkPalindrome(num);
        System.out.println(checked);
        String check = pr.checkArmstrong(num);
        System.out.println(check);
    }
}
