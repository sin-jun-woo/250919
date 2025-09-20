// 이 코드는 'exercise.abstraction'이라는 패키지에 속해 있음을 선언합니다.
package exercise.abstraction;

// 'Fish'라는 이름의 public 클래스를 선언합니다.
// 'Animal' 추상 클래스를 상속(extends)받습니다.
// 따라서 'Animal' 클래스의 추상 메서드인 eat()과 sleep()을 반드시 구현해야 합니다.
public class Fish extends Animal{

    // 속성 (멤버 변수)
    // 'private'으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    // 물고기의 고유한 속성들을 정의합니다.
    private boolean havingPoison; // 독의 유무
    private String livingSea;     // 서식하는 바다

    // 행위 (메서드)

    // 부모 클래스인 Animal의 추상 메서드 'eat'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    // @Override 어노테이션은 컴파일러에게 이 메서드가 부모 클래스의 메서드를 재정의한 것임을 알려줍니다.
    @Override
    public void eat(String food) {
        // "물고기가 [음식]을 주둥이로 먹습니다." 라는 메시지를 형식에 맞춰 콘솔에 출력합니다.
        System.out.printf("물고기가 %s 을 주둥이로 먹습니다.\n", food);
    }

    // 부모 클래스인 Animal의 추상 메서드 'sleep'을 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void sleep() {
        // "물고기가 잠을 자고 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("물고기가 잠을 자고 있습니다.\n");
    }

    // 'Fish' 클래스에만 있는 고유한 메서드입니다. '헤엄친다'는 행위를 정의합니다.
    public void swim() {
        System.out.println("물고기가 헤엄을 치고 있습니다.\n");
    }
}
