// 이 코드는 'mission'이라는 패키지에 속해 있음을 선언합니다.
package mission;

// 'Rectangle'이라는 이름의 public 클래스를 선언합니다.
// 'Shape' 추상 클래스를 상속(extends)받습니다.
// 따라서 'Shape' 클래스의 추상 메서드인 calculateArea()와 calculatePerimeter()를 반드시 구현해야 합니다.
public class Rectangle extends Shape {

    // 속성 (멤버 변수)
    // 'private'으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    // 사각형의 고유한 속성들을 정의합니다.
    private double width;  // 가로 길이
    private double height; // 세로 길이

    // 생성자
    // 'new Rectangle(가로, 세로)'와 같이 객체를 생성할 때 호출됩니다.
    public Rectangle(double width, double height) {
        // 'super(2, "기본색")'을 통해 부모 클래스인 Shape의 생성자를 호출합니다.
        // 사각형은 2차원 도형이고, 기본 색상을 "기본색"으로 초기화합니다.
        super(2, "기본색");
        // 파라미터로 받은 width와 height 값을 이 객체의 필드에 할당합니다.
        this.width = width;
        this.height = height;
    }

    // 'Rectangle' 클래스에만 있는 고유한 메서드입니다. '대각선 길이를 계산한다'는 행위를 정의합니다.
    public double calculateDiagonal(){
        // 피타고라스의 정리(a^2 + b^2 = c^2)를 이용하여 대각선 길이를 계산하고 반환합니다.
        // Math.sqrt()는 제곱근을 구하는 메서드입니다.
        return Math.sqrt(width * width + height * height);
    }

    // 부모 클래스인 Shape의 추상 메서드 'calculateArea'를 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public double calculateArea() {
        // 사각형의 넓이(가로 * 세로)를 계산하여 반환합니다.
        return width * height;
    }

    // 부모 클래스인 Shape의 추상 메서드 'calculatePerimeter'를 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public double calculatePerimeter() {
        // 사각형의 둘레(2 * (가로 + 세로))를 계산하여 반환합니다.
        return 2 * (width + height);
    }

    // private 필드인 'width'의 값을 외부에서 읽을 수 있도록 제공하는 public 메서드(getter)입니다.
    public double getWidth() {
        return width;
    }

    // private 필드인 'height'의 값을 외부에서 읽을 수 있도록 제공하는 public 메서드(getter)입니다.
    public double getHeight() {
        return height;
    }

}
