package org.example;

import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
        int arr[]={1,2,4,5,3,7,6};//single array
        int n=arr.length;
        for (int i = 0; i <n; i++){
            for (int j = 0; j <n-1-i; j++) {
                //swap
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for(int num:arr){
            System.out.print(num + " ");
        }
    }
}
