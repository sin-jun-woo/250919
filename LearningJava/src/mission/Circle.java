// 이 코드는 'mission'이라는 패키지에 속해 있음을 선언합니다.
package mission;

// 'Circle'이라는 이름의 public 클래스를 선언합니다.
// 'Shape' 추상 클래스를 상속(extends)받습니다.
// 따라서 'Shape' 클래스의 추상 메서드인 calculateArea()와 calculatePerimeter()를 반드시 구현해야 합니다.
public class Circle extends Shape {

    // 속성 (멤버 변수)
    // 'private'으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    // 원의 고유한 속성인 반지름(radius)을 정의합니다.
    private double radius;

    // 생성자
    // 'new Circle(반지름)'과 같이 객체를 생성할 때 호출됩니다.
    public Circle(double radius) {
        // 'super(2, "기본색")'을 통해 부모 클래스인 Shape의 생성자를 호출합니다.
        // 원은 2차원 도형이고, 기본 색상을 "기본색"으로 초기화합니다.
        super(2, "기본색");
        // 파라미터로 받은 radius 값을 이 객체의 필드에 할당합니다.
        this.radius = radius;
    }

    // 'Circle' 클래스에만 있는 고유한 메서드입니다. '지름을 계산한다'는 행위를 정의합니다.
    public double calculateDiameter(){
        // 지름(2 * 반지름)을 계산하여 반환합니다.
        return 2 * radius;
    }

    // 부모 클래스인 Shape의 추상 메서드 'calculateArea'를 재정의(Override)하여 구체적인 동작을 구현합니다.
    // @Override 어노테이션은 컴파일러에게 이 메서드가 부모 클래스의 메서드를 재정의한 것임을 알려줍니다.
    @Override
    public double calculateArea() {
        // 원의 넓이(π * 반지름 * 반지름)를 계산하여 반환합니다.
        // Math.PI는 자바에서 제공하는 원주율(π) 상수입니다.
        return Math.PI * radius * radius;
    }

    // 부모 클래스인 Shape의 추상 메서드 'calculatePerimeter'를 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public double calculatePerimeter() {
        // 원의 둘레(2 * π * 반지름)를 계산하여 반환합니다.
        return 2 * Math.PI * radius;
    }

    // private 필드인 'radius'의 값을 외부에서 읽을 수 있도록 제공하는 public 메서드(getter)입니다.
    public double getRadius() {
        return radius;
    }
}
