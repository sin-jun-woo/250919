// 이 코드는 'exercise'라는 패키지에 속해 있음을 선언합니다.
package exercise;

// 'Female'이라는 이름의 public 클래스를 선언합니다.
// 이 클래스는 'EmployeeRole'과 'Wife' 인터페이스를 구현(implements)합니다.
// 따라서 두 인터페이스가 요구하는 모든 추상 메서드를 반드시 구현해야 합니다.
public class Female implements EmployeeRole, Wife{

    // 'name', 'age', 'job'이라는 private 멤버 변수(속성)를 선언합니다.
    // 현재 코드에서는 'age'와 'job'은 선언만 되어 있고 사용되지는 않습니다.
    private String name;
    private int age;
    private String job;

    // 'EmployeeRole' 인터페이스에 정의된 'workTogether' 메서드를 재정의(Override)합니다.
    // 이 메서드는 다른 직장 동료(EmployeeRole)와 함께 일하는 기능을 구현합니다.
    @Override
    public void workTogether(EmployeeRole employeeRole) {
        // 파라미터로 받은 직장 동료 객체의 이름을 가져옵니다.
        String name = employeeRole.getName();
        // "OOO인 직장동료와 업무를 하고 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println(name + "인 직장동료와 업무를 하고 있습니다.");
    }

    // 'Wife' 인터페이스에 정의된 'takeCareHusband' 메서드를 재정의(Override)합니다.
    // 이 메서드는 남편(HusbandRole)을 돌보는 기능을 구현합니다.
    @Override
    public void takeCareHusband(HusbandRole husband) {
        // 파라미터로 받은 남편 객체의 이름을 가져옵니다.
        String name = husband.getName();
        // "OOO인 남편을 케어해줍니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println(name + "인 남편을 케어해줍니다.");
    }

    // 'EmployeeRole'과 'Wife' 인터페이스 양쪽 모두에 정의된 'getName' 메서드를 재정의합니다.
    // 이 메서드는 객체의 이름을 반환하는 기능을 구현합니다.
    @Override
    public String getName() {
        // 이 객체의 'name' 필드 값을 반환합니다.
        return this.name;
    }

    // 'Female' 클래스의 생성자입니다.
    // 객체를 생성할 때 외부에서 이름을 문자열(String)로 받아 초기화하는 역할을 합니다.
    public Female(String name) {
        // 파라미터로 받은 'name' 값을 이 객체의 'this.name' 필드에 할당합니다.
        this.name = name;
    }
}
