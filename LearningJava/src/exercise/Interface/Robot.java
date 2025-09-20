// 이 코드는 'exercise.Interface'라는 패키지에 속해 있음을 선언합니다.
package exercise.Interface;

// 'Robot'이라는 이름의 public 클래스를 선언합니다.
// 'Walkable' 인터페이스를 구현(implements)하므로, '걸을 수 있는' 존재가 됩니다.
// 따라서 Walkable 인터페이스가 요구하는 'walk()' 메서드를 반드시 구현해야 합니다.
public class Robot implements Walkable {

    // 로봇의 속성을 정의하는 private 멤버 변수들입니다.
    // 'private'으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    private String robotID;
    private String modelName;
    private String color;


    // Walkable 인터페이스의 추상 메서드인 'walk()'를 재정의(Override)하여 구체적인 동작을 구현합니다.
    @Override
    public void walk() {
        // "로봇ID( OOO )가 걷고 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("로봇ID( " + robotID + " )가 걷고 있습니다.");
    }

    // 로봇 고유의 기능인 '사람을 돕는다'는 행위를 정의하는 메서드입니다.
    // 파라미터로 Person 객체를 받습니다.
    public void helpPerson(Person person) {
        // 파라미터로 받은 person 객체의 이름을 가져옵니다.
        String name = person.getName();
        // "로봇이 인간 OOO을 돕습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("로봇이 인간 " + name + "을 돕습니다.");
    }

    // 'Robot' 클래스의 생성자입니다.
    // 'new Robot("ID")'와 같이 객체를 생성할 때 호출되며, 로봇의 ID를 초기화하는 역할을 합니다.
    public Robot(String robotID) {
        // 파라미터로 받은 'robotID' 값을 이 객체의 'this.robotID' 필드에 할당합니다.
        this.robotID = robotID;
    }
}
