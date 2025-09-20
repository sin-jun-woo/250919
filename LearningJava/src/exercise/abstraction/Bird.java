// 이 코드는 'exercise.abstraction'이라는 패키지에 속해 있음을 선언합니다.
package exercise.abstraction;

// 'Bird'라는 이름의 public 클래스를 선언합니다.
// 'Animal' 추상 클래스를 상속(extends)받습니다.
// 따라서 'Animal' 클래스의 추상 메서드인 eat()과 sleep()을 반드시 구현해야 합니다.
public class Bird extends Animal {

    // 속성 (멤버 변수)
    // 'private'으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    // 새의 고유한 속성들을 정의합니다.
    // 현재 코드에서는 선언만 되어 있고, 값을 초기화하거나 사용하고 있지는 않습니다.
    private long weight;    // 무게
    private String color;   // 색상

    // 행위 (메서드)

    // 부모 클래스인 Animal의 추상 메서드 'eat'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    // @Override 어노테이션은 컴파일러에게 이 메서드가 부모 클래스의 메서드를 재정의한 것임을 알려줍니다.
    @Override
    public void eat(String food) {
        // "새가 [음식]을 부리로 쪼아 먹고 있습니다." 라는 메시지를 형식에 맞춰 콘솔에 출력합니다.
        System.out.printf("새가 %s 을 부리로 쪼아 먹고 있습니다.\n", food);
    }

    // 부모 클래스인 Animal의 추상 메서드 'sleep'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void sleep() {
        // "새가 잠을 자고 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("새가 잠을 자고 있습니다.\n");
    }

    // 'Bird' 클래스에만 있는 고유한 메서드입니다. '난다'는 행위를 정의합니다.
    public void fly() {
        System.out.println("새가 날고 있습니다.\n");
    }
}
