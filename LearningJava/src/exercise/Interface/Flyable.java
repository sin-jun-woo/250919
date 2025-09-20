// 이 코드는 'exercise.Interface'라는 패키지에 속해 있음을 선언합니다.
package exercise.Interface;

// 'Flyable'이라는 이름의 public 인터페이스를 선언합니다.
// 이 인터페이스는 '날 수 있는' 객체들이 가져야 할 공통적인 능력과 속성을 정의합니다.
public interface Flyable {

    // 속성
    // 인터페이스에 선언된 필드는 자동으로 'public static final' 특성을 가지는 상수가 됩니다.
    // 'atmosphereLimit'는 대기권을 의미하는 상수로, 값은 476입니다.
    long atmosphereLimit = 476; // 대기권

    // 아래는 주석 처리된 추상 메서드입니다.
    // 만약 주석이 해제되면, 이 인터페이스를 구현하는 모든 클래스는 fly() 메서드를 반드시 구현해야 합니다.
//    void fly();

    // 'default' 메서드는 인터페이스에 미리 구현된 코드를 포함할 수 있습니다. (Java 8 이상)
    // 이 인터페이스를 구현하는 클래스는 이 메서드를 그대로 사용하거나, 필요에 따라 재정의(Override)할 수 있습니다.
    default void fly() {
        System.out.println("<정보> 현재 이 사물은 날고 있습니다.");
    }

    // 'static' 메서드는 인터페이스 자체에 소속된 메서드입니다. (Java 8 이상)
    // 이 메서드는 객체를 통해 호출하는 것이 아니라, 'Flyable.printLanding()'처럼 인터페이스 이름을 통해 직접 호출합니다.
    static void printLanding() {
        System.out.println("<경보> 현재 이 사물은 공중에 있습니다.");
    }
}
