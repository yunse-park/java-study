package ch16.sec03;

public class ParameterLambdaExample {

    @FunctionalInterface
    interface MessageSender {
        void send(String name, String message);
    }

    public static void main(String[] args) {

        MessageSender sender = (name, message) -> {
            System.out.println("수신자: " + name);
            System.out.println("메시지: " + message);
        };

        sender.send("Kim", "입금이 완료되었습니다.");
        sender.send("Lee", "출금이 완료되었습니다.");
    }
}