package org.vdb.string;

import java.util.Arrays;

public class RepeatedCharacterExample {

    static void main(String[] args) {

        String s="vivek";

        char ch[]=s.toLowerCase().toCharArray();

        Arrays.sort(ch);

        for(int i=0;i<ch.length;i++)
        {
            int count=1;

            char temp=ch[i];

            for(int j=i+1;j<ch.length;j++)
            {
                if(ch[i]==ch[j])
                {
                    count++;
                    i++;
                }
            }

            if(count>1)
            {
                System.out.println(temp+" "+count);
            }

        }

    }

}
