package org.example;
import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {2, 4, 3, 1, 5, 6};
        int i;
        for (i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        System.out.println("Enter the search number");
        int key = sc.nextInt();
        for (int nums:arr) {
            if (key == nums) {
                System.out.println("Element is find "+key);
            }
            else {
                System.out.println("Element is not find "+key);

            }
        }
    }
}
