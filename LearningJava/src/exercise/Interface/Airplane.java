// 이 코드는 'exercise.Interface'라는 패키지에 속해 있음을 선언합니다.
package exercise.Interface;

// 'Airplane'이라는 이름의 public 클래스를 선언합니다.
// 'Flyable' 인터페이스를 구현(implements)하므로, '날 수 있는' 존재가 됩니다.
// 따라서 Flyable 인터페이스가 요구하는 기능(메서드)을 반드시 구현해야 합니다.
public class Airplane implements Flyable {

    // 속성 (멤버 변수)
    // 'private'으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    // 비행기의 고유한 속성들을 정의합니다.
    private String airplaneID;          // 비행기 식별 ID
    private long remainingFuelAmount;   // 남은 연료량
    private long maximumCapacity;       // 최대 수용 인원 또는 용량 (현재 코드에서는 사용되지 않음)

    // Flyable 인터페이스의 메서드를 재정의(Override)합니다.
    // 인터페이스의 fly()는 기본(default) 구현이 있지만, Airplane 클래스에 맞게 동작을 새로 정의합니다.
    @Override
    public void fly() {
        // "비행기 ID ( [ID] )가 납니다" 라는 메시지를 콘솔에 출력합니다.
        System.out.println("비행기 ID (" + airplaneID + ")가 납니다");
    }

    // 비행기 고유의 기능인 '연료를 재급유한다'는 행위를 정의하는 메서드입니다.
    public void refillFuel(long fuel) {
        // 파라미터로 받은 fuel 만큼 현재 연료량(remainingFuelAmount)을 증가시킵니다.
        remainingFuelAmount += fuel;
    }

    // 'Airplane' 클래스의 생성자입니다.
    // 'new Airplane("ID")'와 같이 객체를 생성할 때 호출되며, 비행기의 ID를 초기화하는 역할을 합니다.
    public Airplane(String airplaneID) {
        // 파라미터로 받은 'airplaneID' 값을 이 객체의 'this.airplaneID' 필드에 할당합니다.
        this.airplaneID = airplaneID;
    }
}
