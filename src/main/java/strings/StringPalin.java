package strings;

public class StringPalin {
    public static void main(String[] args) {
        String str="Madams";
        String strrev="";
        for (int i=str.length()-1;i>=0;i--)
        {
            strrev =strrev+str.charAt(i);
        }
        System.out.println("Reverse string :"+strrev);
        if(strrev.equalsIgnoreCase(str)){
            System.out.println("String is Palindrome");
        }
        else {
            System.out.println("String is not Palindrome");

        }
    }
}
