// 이 코드는 'exercise'라는 패키지에 속해 있음을 선언합니다.
package exercise;

// 'EmployeeRole'이라는 이름의 public 인터페이스를 선언합니다.
// 이 인터페이스는 '직장 동료'의 역할을 정의합니다.
// 이 인터페이스를 구현(implements)하는 클래스는 '직장 동료'로서의 행동을 할 수 있게 됩니다.
public interface EmployeeRole {

    // '함께 일한다'는 행위를 정의하는 추상 메서드입니다.
    // 이 인터페이스를 구현하는 클래스는 반드시 이 메서드를 구체적으로 구현해야 합니다.
    // 파라미터로 다른 EmployeeRole 객체를 받아서, 해당 동료와 함께 일하는 기능을 수행합니다.
    void workTogether(EmployeeRole employeeRole);

    // '이름을 가져온다'는 행위를 정의하는 추상 메서드입니다.
    // 이 인터페이스를 구현하는 클래스는 반드시 이 메서드를 구현하여 이름을 문자열(String)로 반환해야 합니다.
    String getName();
}
