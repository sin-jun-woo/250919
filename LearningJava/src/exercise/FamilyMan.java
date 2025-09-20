// 이 코드는 'exercise'라는 패키지에 속해 있음을 선언합니다.
package exercise;

// 'FamilyMan'이라는 이름의 public '추상 클래스'를 선언합니다.
// - 'abstract' 키워드는 이 클래스가 미완성 설계도임을 의미하며, 단독으로 객체를 생성할 수 없습니다.
// - 다른 클래스(예: Male)가 이 클래스를 '상속(extends)'하여 공통 기능을 물려받는 용도로 사용됩니다.
// - 'FamilyRole' 인터페이스를 구현(implements)하므로, FamilyRole이 요구하는 기능들을 가져야 합니다.
public abstract class FamilyMan implements FamilyRole {
    // 'name'이라는 이름의 protected 멤버 변수(필드)를 선언합니다.
    // 'protected'는 이 클래스를 상속받는 자식 클래스(예: Male, MaleTwo)에서 직접 접근할 수 있도록 허용합니다.
    protected String name;

    // FamilyRole(정확히는 DaddyRole) 인터페이스의 'educateBaby' 메서드를 재정의(Override)하여 구현합니다.
    // 이 클래스를 상속받는 모든 자식 클래스는 이 기능을 공통으로 사용하게 됩니다.
    @Override
    public void educateBaby(Baby baby) {
        // 파라미터로 받은 baby 객체의 이름을 가져옵니다.
        String name = baby.getName();
        // "OOO 아기를 열심히 교육하고 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println(name + " 아기를 열심히 교육하고 있습니다.");
    }

    // FamilyRole(정확히는 HusbandRole) 인터페이스의 'takeCareWife' 메서드를 재정의(Override)하여 구현합니다.
    // 이 클래스를 상속받는 모든 자식 클래스는 이 기능 또한 공통으로 사용하게 됩니다.
    @Override
    public void takeCareWife(Wife wife) {
        // 파라미터로 받은 wife 객체의 이름을 가져옵니다.
        String name = wife.getName();
        // "OOO인 아내를 성심성의껏 케어합니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println(name + "인 아내를 성심성의껏 케어합니다.");
    }

    // 참고: FamilyRole 인터페이스는 'getName()' 메서드도 요구하지만, 이 추상 클래스에서는 구현하지 않았습니다.
    // 따라서 이 클래스를 상속받는 구체적인 클래스(Male, MaleTwo 등)가 반드시 'getName()'을 구현해야 합니다.
    // 이것이 이 클래스가 'abstract'로 선언되어야 하는 이유 중 하나입니다.
}
