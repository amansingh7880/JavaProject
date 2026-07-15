package strings;

import java.util.Scanner;

public class CheckingOcc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "MadaM is a good leady";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == ' ') {
                continue;
            }
            int count = 0;
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == c) {
                    count++;
                }
            }
            if (str.indexOf(c) == i) {
                System.out.println(c + " = " + count);
            }

        }
    }
}