package ex04;

import java.util.ArrayList;
import java.util.List;

public class StreamEX01 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4);

        // 1. 가공
        List<Integer> newList = list.stream() // 개울에 던지기
                .map(i -> i*2) // 가공 혹은 연산
                .toList(); // 수집

        for (Integer i : newList){
            System.out.println(i);
        }
        System.out.println("==============");

        // 2. filter
        List<Integer> newList2 = list.stream()
                .map(i -> i+1) // 2,3,4,5
                .peek(i -> System.out.print(i+" ")) // 중간 확인 peek
                .filter(i -> i < 3) // 2
                .toList(); // 수집

        System.out.println();
        for (Integer i : newList2){
            System.out.print(i+" ");
        }
        System.out.println();
        System.out.println("=================");

        // 3. MAX
        int maxNum = list.stream()
                .mapToInt(i -> i)
                .max()
                .getAsInt();
        System.out.println(maxNum);
        System.out.println("===============");

        // 4. limit
        List<Integer> newList4 = list.stream()
                .limit(2)
                .toList();
        for (Integer i : newList4){
            System.out.print(i+" ");
        }

    }
}
