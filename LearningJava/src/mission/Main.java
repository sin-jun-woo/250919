// 이 코드는 'mission'이라는 패키지에 속해 있음을 선언합니다.
package mission;

// 프로그램의 실행을 담당하는 Main 클래스입니다.
public class Main {

    // 자바 프로그램의 시작점인 main 메서드입니다.
    public static void main(String[] args) {
        // 반지름이 5.0인 Circle(원) 객체를 생성합니다.
        Circle circle = new Circle(5.0);
        // Circle 생성자에서 super()로 설정한 Shape의 기본 색상을 출력합니다.
        System.out.println("기본 원 색상: " + circle.getColor());
        // Circle 생성자에서 super()로 설정한 Shape의 기본 차원을 출력합니다.
        System.out.println("기본 원 차원: " + circle.getDimension());
        // 원의 색상을 "빨강"으로 변경합니다.
        circle.setColor("빨강");

        // Circle 객체의 정보를 출력합니다.
        System.out.println("원 반지름: " + circle.getRadius());
        System.out.println("원 지름: " + circle.calculateDiameter());
        System.out.println("원 둘레: " + circle.calculatePerimeter());
        System.out.println("원 면적: " + circle.calculateArea());
        System.out.println("원 색상: " + circle.getColor());

        // 구분을 위한 줄을 출력합니다.
        System.out.println("---------------------------------------------");

        // 가로 4.0, 세로 6.0인 Rectangle(사각형) 객체를 생성합니다.
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        // Rectangle 생성자에서 super()로 설정한 Shape의 기본 색상을 출력합니다.
        System.out.println("기본 직사각형 색상: " + rectangle.getColor());
        // Rectangle 생성자에서 super()로 설정한 Shape의 기본 차원을 출력합니다.
        System.out.println("기본 직사각형 차원: " + rectangle.getDimension());

        // 사각형의 색상을 "파랑"으로 변경합니다.
        rectangle.setColor("파랑");

        // Rectangle 객체의 정보를 출력합니다.
        System.out.println("직사각형 가로 길이: " + rectangle.getWidth());
        System.out.println("직사각형 세로 길이: " + rectangle.getHeight());
        System.out.println("직사각형 대각선 길이: " + rectangle.calculateDiagonal());
        System.out.println("직사각형 면적: " + rectangle.calculateArea());
        System.out.println("직사각형 둘레길이: " + rectangle.calculatePerimeter());
        System.out.println("직사각형 색상: " + rectangle.getColor());
    }

}
