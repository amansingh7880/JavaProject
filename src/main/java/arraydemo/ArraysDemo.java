package arraydemo;
import java.util.*;
public class ArraysDemo {
    public static void main(String[] args) {
        //array direct inputs
        int nums[] = {1, 2, 3, 4, 5};

        char name[] = {'A', 'c', 'd', 'e'};
        // display character elements
        System.out.println("Display Character elements");
        for (char dis2 : name) {
            System.out.println(dis2 + " ");
        }
        // System.out.println(name[0]);
        System.out.println("Display Integer element");
        for (int dis : nums) {
            System.out.print(dis + " ");
        }
        System.out.println();
        // using scanner class
        Scanner sc = new Scanner(System.in);
        int size;
        int i = 0;
        System.out.println("Enter the size of element");
        size = sc.nextInt();
        int arr[] = new int[size];
        System.out.println("Enter the element");
        for (i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        //display the element using for loop
        System.out.println("Display the element");
        for (i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        //using for each loops
        //for(datatype var_name:array name)
        System.out.println("Display the element using for each loops");
        for (int ele : arr) {
            System.out.println(ele);
        }
        System.out.println("Enter the searching element :");
        int search = sc.nextInt();
        int key;
        boolean found = false;
        for (key = 0; key < arr.length; key++) {
            if (search== arr[key] ) {
                System.out.println("Element is find");
              //  found=true;
                break;
            }
            else {
                System.out.println("Element is not find");
                break;
            }
        }

//        if(!found){
//            System.out.println("Element is not find");
//        }

    }
}
