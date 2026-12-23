package ch16.sec05;

public class InstanceMethodReferenceExample {

    @FunctionalInterface
    interface Formatter {
        String format(String value);
    }

    @FunctionalInterface
    interface Comparer {
        int compare(String a, String b);
    }

    public static void main(String[] args) {

        String prefix = "ACC-";

        // 특정 객체의 인스턴스 메소드 참조
        Formatter lambda = value ->
            prefix.concat(value);

        Formatter reference = prefix::concat;

        System.out.println(
            lambda.format("1001")
        );

        System.out.println(
            reference.format("1002")
        );

        // 임의 객체의 인스턴스 메소드 참조
        Comparer comparer =
            String::compareToIgnoreCase;

        System.out.println(
            comparer.compare("Java", "JAVA")
        );
    }
}