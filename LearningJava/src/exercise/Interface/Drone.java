// 이 코드는 'exercise.Interface'라는 패키지에 속해 있음을 선언합니다.
package exercise.Interface;

// 'Drone'이라는 이름의 public 클래스를 선언합니다.
// 'Flyable' 인터페이스를 구현(implements)하므로, '날 수 있는' 존재가 됩니다.
public class Drone implements Flyable{

    // 드론의 속성을 정의하는 private 멤버 변수들입니다.
    // 'private'으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    // 현재 코드에서는 선언만 되어 있고, 값을 초기화하거나 사용하고 있지는 않습니다.
    private String droneID;
    private long remainingFuelAmount;
    private long remainingFileStorage;

    // 드론 고유의 기능인 '사진을 찍는다'는 행위를 정의하는 메서드입니다.
    public void takePicture() {
        // Flyable 인터페이스에 정의된 static 메서드인 printLanding()을 호출합니다.
        // 인터페이스의 static 메서드는 '인터페이스이름.메서드이름()' 형식으로 호출합니다.
        Flyable.printLanding();
        // "이 드론은 사진을 찍고 있습니다." 라는 메시지를 콘솔에 출력합니다.
        System.out.println("이 드론은 사진을 찍고 있습니다.");
    }
}
