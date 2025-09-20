// 이 코드는 'exercise.abstraction'이라는 패키지에 속해 있음을 선언합니다.
package exercise.abstraction;

// 'Animal'이라는 이름의 public 추상 클래스를 선언합니다.
// 'abstract' 키워드가 붙어있기 때문에, 이 클래스로는 직접 객체(인스턴스)를 생성할 수 없습니다.
// 다른 클래스에게 공통적인 속성과 행위를 물려주기 위한 '설계도' 역할을 합니다.
public abstract class Animal {

    // 속성 (멤버 변수)
    // 'protected' 접근 제어자는 이 'gender' 변수가
    // 1. 같은 패키지('exercise.abstraction') 내의 다른 클래스에서 접근 가능하고,
    // 2. 다른 패키지에 있더라도 'Animal'을 상속받은 자식 클래스에서 접근 가능함을 의미합니다.
    protected String gender;

    // 행위 (메서드)

    // '먹는다'는 행위를 정의하는 추상 메서드입니다.
    // 'abstract'로 선언되어 메서드의 본문({})이 없습니다.
    // 이 'Animal' 클래스를 상속받는 자식 클래스는 반드시 'eat' 메서드를 자신의 상황에 맞게
    // 구체적으로 구현(재정의, Override)해야 합니다.
    public abstract void eat(String food);

    // '잠을 잔다'는 행위를 정의하는 추상 메서드입니다.
    // 'eat' 메서드와 마찬가지로, 이 클래스를 상속받는 자식 클래스는
    // 반드시 'sleep' 메서드를 구체적으로 구현해야 합니다.
    public abstract void sleep();
}
