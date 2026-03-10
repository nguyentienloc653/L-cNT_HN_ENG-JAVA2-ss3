package stream;

import java.util.Arrays;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        Random num = new Random();
        List<Integer> list = Stream.generate(() -> num.nextInt(400)-200)
                .limit(1000)
                .toList();
        System.out.println(list.subList(0, 10));
        //loc va in ra man hinh so nguyen duon

        list.stream()
                .filter(value -> value > 0)
                .forEach(System.out::println);
    }
}
