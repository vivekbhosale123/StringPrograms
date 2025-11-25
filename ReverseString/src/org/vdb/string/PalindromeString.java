package org.vdb.string;

public class PalindromeString {

    static void main(String[] args) {

        String s="madaM";

        String pal="";

        for(int i=s.length()-1;i>=0;i--)
        {
            pal=pal+s.charAt(i);
        }

//        if(s.equalsIgnoreCase(pal))
//        {
//            IO.println("palindrome");
//        }else{
//            IO.println("not palindrome");
//        }

        System.out.println(s.equalsIgnoreCase(pal)?"palindrome":"not palindrome");




    }

}
