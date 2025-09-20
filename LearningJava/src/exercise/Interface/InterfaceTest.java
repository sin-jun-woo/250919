// 이 코드는 'exercise.Interface'라는 패키지에 속해 있음을 선언합니다.
package exercise.Interface;

// 프로그램의 실행을 담당하는 'InterfaceTest' 클래스입니다.
public class InterfaceTest {
    // 자바 프로그램의 시작점인 main 메서드입니다.
    public static void main(String[] args) {

        // --- 인터페이스의 속성(필드) 사용 ---
        // Flyable 인터페이스에 선언된 정적(static) 상수 'atmosphereLimit'를 출력합니다.
        // 인터페이스의 필드는 기본적으로 public static final 이므로, 객체 생성 없이 바로 접근 가능합니다.
        System.out.println(Flyable.atmosphereLimit);
        // 아래 코드는 주석 처리되어 있습니다. final로 선언된 상수는 값을 변경할 수 없기 때문에 에러가 발생합니다.
        // Flyable.atmosphereLimit = 100;    // 불가능

        // --- Flyable 인터페이스를 사용한 다형성 ---
        // Bird 객체를 생성하고, Flyable(날 수 있는) 인터페이스 타입의 변수 'bird'에 할당합니다.
        // 이는 Bird 객체를 '날 수 있는 존재'라는 관점에서 바라보겠다는 의미입니다. (다형성)
        Flyable bird = new Bird();
        // Airplane 객체를 생성하고, 마찬가지로 Flyable 인터페이스 타입의 변수 'airplane'에 할당합니다.
        Flyable airplane = new Airplane("AB1112");

        // bird 변수를 통해 fly() 메서드를 호출합니다. Bird 클래스에 재정의된 fly()가 실행됩니다.
        bird.fly();
        // 아래 코드는 주석 처리되어 있습니다. 'bird' 변수는 Flyable 타입이므로,
        // Flyable 인터페이스에 정의되지 않은 eat() 메서드는 호출할 수 없습니다.
        // bird.eat();   // 불가능
        // airplane 변수를 통해 fly() 메서드를 호출합니다. Airplane 클래스에 재정의된 fly()가 실행됩니다.
        airplane.fly();

        // --- Walkable 인터페이스를 사용한 다형성 ---
        // Person 객체를 생성하고, Walkable(걸을 수 있는) 인터페이스 타입의 변수 'person'에 할당합니다.
        Walkable person = new Person();
        // Robot 객체를 생성하고, 마찬가지로 Walkable 인터페이스 타입의 변수 'robot'에 할당합니다.
        Walkable robot = new Robot("RB1233");

        // person 변수를 통해 walk() 메서드를 호출합니다. Person 클래스에 재정의된 walk()가 실행됩니다.
        person.walk();
        // robot 변수를 통해 walk() 메서드를 호출합니다. Robot 클래스에 재정의된 walk()가 실행됩니다.
        robot.walk();

        // 도움을 받을 Person 객체를 생성합니다.
        Person person2 = new Person();
        person2.setName("아이유");

        // --- 다운캐스팅(Downcasting) ---
        // 'robot' 변수가 참조하는 실제 객체가 'Robot' 클래스의 인스턴스인지 확인합니다.
        // 이 검사는 ClassCastException(잘못된 형변환 예외)을 방지하기 위한 안전장치입니다.
        if (robot instanceof Robot) {
            // 확인이 되었으므로, Walkable 타입의 'robot' 변수를 원래의 Robot 타입으로 강제 형변환합니다.
            // 이를 '다운캐스팅'이라고 합니다.
            Robot robot2 = (Robot) robot;
            // 이제 'robot2' 변수로는 Robot 클래스에만 정의된 고유 메서드(예: helpPerson())를 호출할 수 있습니다.
            robot2.helpPerson(person2);
        }
    }
}
