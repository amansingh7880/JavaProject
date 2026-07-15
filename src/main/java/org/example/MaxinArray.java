package org.example;

import java.util.Scanner;

public class MaxinArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size array");
        int size=sc.nextInt();
        int arr[]=new int[size];
        int i;
        System.out.println("Enter the element in array");
        for (i = 0; i <arr.length ; i++) {
            arr[i] = sc.nextInt();
        }
        int max=arr[0];
        int min=arr[0];
        //display elements
        System.out.println("Display the element");
        for (int ele:arr){
            System.out.println(ele);
        }
        for (i = 1; i <arr.length ; i++) {
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        //print the largest element in array
        System.out.println("Largest element is :"+max);
        System.out.println("Minimum element is :"+min);
    }
}
