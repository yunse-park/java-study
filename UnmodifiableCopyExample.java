package ch15.sec08;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UnmodifiableCopyExample {
    public static void main(String[] args) {

        List<String> original =
            new ArrayList<>(List.of("A", "B"));

        // 수정할 수 없는 복사본
        List<String> snapshot =
            List.copyOf(original);

        // 원본을 참조하는 수정 불가능한 뷰
        List<String> view =
            Collections.unmodifiableList(original);

        original.add("C");

        System.out.println("원본: " + original);
        System.out.println("복사본: " + snapshot);
        System.out.println("뷰: " + view);
    }
}