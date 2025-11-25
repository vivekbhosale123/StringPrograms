package org.vdb.string;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RepeatedCharacterUsingStream {

    static void main(String[] args) {

        String s="vivek";

        Map<Character,Long> map=s.toLowerCase().chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

//        map.forEach((k,v)->{
//            if(v>1)
//            {
//                System.out.println(k+": "+v);
//            }
//        });

        map.entrySet().stream().filter(v->v.getValue()>1).forEach(System.out::println);

    }

}
