// 이 코드는 'exercise.abstraction'이라는 패키지에 속해 있음을 선언합니다.
package exercise.abstraction;

// 'Person'이라는 이름의 public 클래스를 선언합니다.
// 'Animal' 추상 클래스를 상속(extends)받습니다.
// 따라서 'Animal' 클래스의 추상 메서드인 eat()과 sleep()을 반드시 구현해야 합니다.
public class Person extends Animal{

    // 속성 (멤버 변수)
    // 'private'으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    // 사람의 고유한 속성들을 정의합니다.
    private String name;    // 이름
    private String job;     // 직업
    private int height;    // 키

    // 행위 (메서드)

    // 부모 클래스인 Animal의 추상 메서드 'eat'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    // @Override 어노테이션은 컴파일러에게 이 메서드가 부모 클래스의 메서드를 재정의한 것임을 알려줍니다.
    @Override
    public void eat(String food) {
        // "사람이 [음식]을 젓가락으로 먹는다." 라는 메시지를 형식에 맞춰 콘솔에 출력합니다.
        System.out.printf("사람이 %s을 젓가락으로 먹는다.\n", food);
    }

    // 부모 클래스인 Animal의 추상 메서드 'sleep'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void sleep() {
        // "사람이 자고 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("사람이 자고 있습니다.\n");
    }

    // 'Person' 클래스에만 있는 고유한 메서드입니다. '일한다'는 행위를 정의합니다.
    // (메서드 이름은 work이지만, 출력 내용은 "사람이 걷고 있습니다."로 되어 있습니다.)
    public void work() {
        System.out.println("사람이 걷고 있습니다.\n");
    }
}
