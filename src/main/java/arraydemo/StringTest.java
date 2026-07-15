package arraydemo;

import java.util.*;
import java.util.concurrent.CompletableFuture;

public class StringTest {
    public static void main(String[] args) {
        String s1 = new String("Java");
        String s2 = new String("Java");
        String s3=new


                String("Java");
        String s4 =("Java");
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));
        System.out.println(s3 == s4);
        System.out.println(s3.equals(s4));
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> "Hello")
                .thenApply(s -> s + " World")
                .thenApply(String::toUpperCase);
        System.out.println(future.join());
        List<Integer>list1= Arrays.asList(1,23,2,25,4,3,6,1,2,4);
        System.out.println("Before change the duplicate elements");
        for (int ele:list1){
            System.out.println(ele);
        }
        System.out.println("After change the duplicate elements");
        Set<Integer>set=new HashSet<>(list1);
        for(int disp:set){
            System.out.println(disp);
        }
        List<String>strlist=Arrays.asList("aman","xyz","abc","bcd","dimpal");
        List<String>list3=new ArrayList<>();
        for (String disp:strlist){
            list3.add(disp.toUpperCase());
        }
        System.out.println("Original List: " + strlist);
        System.out.println("Uppercase List: " +list3);
    }
}
