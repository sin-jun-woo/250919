// 이 코드는 'exercise'라는 패키지에 속해 있음을 선언합니다.
package exercise;

// 프로그램의 실행을 담당하는 'InterfaceTest' 클래스입니다.
public class InterfaceTest {
    // 자바 프로그램의 시작점인 main 메서드입니다.
    public static void main(String[] args) {

        // 시나리오: "철수"라는 이름의 한 남성(Male)이 남편, 아빠, 회사원 3가지 역할을 수행합니다.

        // --- 1. 남편으로서의 역할 ---
        // "철수"라는 이름으로 Male 객체를 생성하고, HusbandRole(남편 역할) 타입의 변수에 할당합니다.
        // 이는 Male 객체를 '남편'이라는 관점에서 바라보겠다는 의미입니다. (다형성)
        // 이제 'male' 변수로는 HusbandRole에 정의된 메서드만 호출할 수 있습니다.
        HusbandRole male = new Male("철수");
        // "아이유"라는 이름으로 Female 객체를 생성하고, Wife(아내) 타입의 변수에 할당합니다.
        Wife wife = new Female("아이유");

        // HusbandRole 인터페이스의 default 메서드인 sayLoveEveryDay()를 호출합니다.
        // FamilyRole에서 재정의된 메서드가 실행됩니다.
        male.sayLoveEveryDay();
        // HusbandRole 인터페이스의 takeCareWife() 메서드를 호출하여 아내를 돌봅니다.
        male.takeCareWife(wife);

        System.out.println(); // 가독성을 위한 줄바꿈

        // --- 2. 아빠로서의 역할 ---
        // 위에서 생성한 'male' 객체를 DaddyRole(아빠 역할) 타입으로 강제 형변환합니다.
        // 원래 Male 객체는 DaddyRole을 구현하고 있으므로 이 형변환은 안전하게 성공합니다.
        // 이제 'maleDaddy' 변수로는 DaddyRole에 정의된 메서드를 호출할 수 있습니다.
        DaddyRole maleDaddy = (DaddyRole) male;
        // "정우성"이라는 이름의 Baby 객체를 생성합니다.
        Baby baby = new Baby("정우성");

        // DaddyRole 인터페이스의 educateBaby() 메서드를 호출하여 아기를 교육합니다.
        maleDaddy.educateBaby(baby);
        // DaddyRole 인터페이스의 default 메서드인 sayLoveEveryDay()를 호출합니다.
        // FamilyRole에서 재정의된 메서드가 실행됩니다.
        maleDaddy.sayLoveEveryDay();

        System.out.println(); // 가독성을 위한 줄바꿈

        // --- 3. 회사원으로서의 역할 ---
        // 'maleDaddy'로 참조되던 객체(결국은 맨 처음의 "철수" Male 객체)를
        // 이번에는 EmployeeRole(회사원 역할) 타입으로 강제 형변환합니다.
        // 이제 'maleEmployee' 변수로는 EmployeeRole에 정의된 메서드를 호출할 수 있습니다.
        EmployeeRole maleEmployee = (EmployeeRole) maleDaddy;
        // "민철"이라는 이름의 MaleTwo 객체를 생성하고, EmployeeRole 타입의 변수에 할당합니다.
        EmployeeRole maleEmployeeTwo = new MaleTwo("민철");

        // EmployeeRole 인터페이스의 workTogether() 메서드를 호출하여 동료와 함께 일합니다.
        maleEmployee.workTogether(maleEmployeeTwo);

    }
}
