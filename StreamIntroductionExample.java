package ch17.sec01;

import java.util.List;

public class StreamIntroductionExample {
    public static void main(String[] args) {

        List<String> languages =
            List.of("Java", "SQL", "Spring Boot");

        // 기존 for-each 방식
        System.out.println("=== for-each ===");

        for (String language : languages) {
            System.out.println(language);
        }

        // 스트림과 람다식
        System.out.println("=== Stream ===");

        languages.stream().forEach(
                language -> System.out.println(language)
            );
    }
}