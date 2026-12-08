package chap06.p05;

public class CarTest {

	public static void main(String[] args) {
		// 절차지향 방식 자동차(컬러, 엔진종류, 운전자이름, 운전자면허번호) 운전,정지
		// 자동차 변수 1.컬러(color) 2.엔진종류(type), 3.운전자이름(name) 4.운전자면허번호(int on)
		Car car = new Car();
		Car car2 = new Car("하얀색", "디젤", "제우스" , 12345679, false);
		//프로그램시작
				//1.
				car.setColor("하얀색");
				car.setType("디젤");
				
				//2. 운전자의 이름과 면허번호를 지정
				car.setName("제우스");
				car.setNo(12345679);
				
				//3.운전자는 자동차를 운전한다.
				car.drive();
				
				//4. 장애물 감지한다.
				car.setObstacleFlag(false);
				
				if (car.isObstacleFlag() == true) {
					System.out.printf("장애물이 존해합니다. \n");
					car.stop();
				} else {
					System.out.printf("장애물이 존재하지 않습니다. \n");
				}
				car.drive();
				
				car2.setObstacleFlag(false);
				
				if (car2.isObstacleFlag() == true) {
					System.out.printf("장애물이 존해합니다. \n");
					car2.stop();
				} else {
					System.out.printf("장애물이 존재하지 않습니다. \n");
				}
				car2.drive();
	}
}
	



