import java.util.Scanner;

public class Calculator {
    // 덧셈 메소드 
    public static int add(int a, int b) {
        return a + b;
    }
    // 뺄셈 메소드
    public static int sub(int a, int b) {
        return a - b;
    }
    // 곱셈 메소드
    public static int mul(int a, int b) {
        return a * b;
    }
    //나눗셈 메소드
    public static int div(int a, int b) {
        return a / b;
    }

    

    public static void main(String[] args) {
        System.out.println("계산기 어플");

        
        Scanner scanner = new Scanner(System.in);

        System.out.print("첫 번째 숫자를 입력하세요:");
        int first = scanner.nextInt();
        System.out.print("두 번째 숫자를 입력하세요: ");
        int second = scanner.nextInt();
        System.out.println("덧셈 결과: " + add(first, second));
        System.out.println("뺄셈 결과: " + sub(first, second));
        System.out.println("곱셈 결과: " + mul(first, second));
        if (second != 0) {
            System.out.println("나눗셈 결과: " + div(first, second));
        } else {
            System.out.println("나눗셈 결과: 0으로 나눌 수 없습니다.");
        }
        scanner.close();
    }
}