package ch16.sec02;

public class NoParameterLambdaExample {

    @FunctionalInterface
    interface Notification {
        void send();
    }

    public static void main(String[] args) {

        // 실행문이 하나인 경우
        Notification notice1 =
            () -> System.out.println("거래가 완료되었습니다.");

        // 실행문이 여러 개인 경우
        Notification notice2 = () -> {
            System.out.println("잔액을 확인하세요.");
            System.out.println("거래 내역을 저장했습니다.");
        };

        notice1.send();
        notice2.send();
    }
}