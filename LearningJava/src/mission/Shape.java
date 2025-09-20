// 이 코드는 'mission'이라는 패키지에 속해 있음을 선언합니다.
package mission;

// 'Shape'라는 이름의 public 추상 클래스를 선언합니다.
// 'abstract' 키워드가 붙어있기 때문에, 이 클래스로는 직접 객체(인스턴스)를 생성할 수 없습니다.
// 다른 도형 클래스(Circle, Rectangle 등)에게 공통적인 특징을 물려주기 위한 '설계도' 역할을 합니다.
public abstract class Shape {

    // 속성 (멤버 변수)
    // 'private'으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    // 캡슐화를 위해 getter/setter를 통해 접근해야 합니다.
    private int dimension;    // 도형의 차원 (예: 2차원, 3차원)
    private String color;     // 도형의 색상

    // 행위 (메서드)

    // '넓이를 계산한다'는 행위를 정의하는 추상 메서드입니다.
    // 'abstract'로 선언되어 메서드의 본문({})이 없습니다.
    // 이 클래스를 상속받는 자식 클래스(Circle, Rectangle 등)는
    // 반드시 자신의 모양에 맞는 넓이 계산법을 구체적으로 구현(재정의, Override)해야 합니다.
    public abstract double calculateArea();

    // '둘레를 계산한다'는 행위를 정의하는 추상 메서드입니다.
    // 'calculateArea'와 마찬가지로, 자식 클래스에서 반드시 구현해야 합니다.
    public abstract double calculatePerimeter();

    // 생성자
    // 자식 클래스에서 'super(차원, 색상)' 형태로 호출되어,
    // 도형 객체가 생성될 때 dimension과 color 값을 초기화하는 역할을 합니다.
    public Shape(int dimension, String color) {
        this.dimension = dimension;
        this.color = color;
    }

    // private 필드인 'color'의 값을 외부에서 읽을 수 있도록 제공하는 public 메서드(getter)입니다.
    public String getColor() {
        return color;
    }

    // private 필드인 'color'의 값을 외부에서 설정할 수 있도록 제공하는 public 메서드(setter)입니다.
    public void setColor(String color) {
        this.color = color;
    }

    // private 필드인 'dimension'의 값을 외부에서 읽을 수 있도록 제공하는 public 메서드(getter)입니다.
    public int getDimension() {
        return dimension;
    }

}
