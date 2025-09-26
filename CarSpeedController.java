
public class CarSpeedController {
	private int speed;
	private int fuel;

	public CarSpeedController(int fuel) {
		this.speed = 0;
		this.fuel = fuel;
		
	}
	public void accelerate(int speedvalue) {
		if(fuel > 0) {
			speed += speedvalue;
			if(speed > 200) {
				speed = 200;
			}
			fuel--;
			
			System.out.println("Accelerated! Speed : "+ speed +"km/h |fuel left: "+fuel);
		}else {
			System.out.println("Cannot Accelerate, no fuel!");
		}
	}
	public void brake(int value) {
		speed -= value;
    if(speed < 0) {
    	speed =0;
    }
    System.out.println("Braked! speed: "+ speed+" km/h | fuel left: "+fuel);
    
	}
	public void refuel(int liter) {
		if(liter >0) {
			fuel += liter;
			System.out.println("Refueled! "+ liter+" liters. Current fuel: "+ fuel);
		}else {
			System.out.println("Invalid Refuel amount.");
		}
	}
	public void carStatus() {
		System.out.println("Car Status -> speed "+ speed +"km/h |fuel :" +fuel );
	}

	public static void main(String[] args) {
		CarSpeedController myCar = new CarSpeedController(4);
		myCar.carStatus();
		myCar.accelerate(60);
		myCar.accelerate(130);
		myCar.brake(40);
		myCar.refuel(3);
		myCar.accelerate(180);
		myCar.carStatus();
		
		
		

	}

}
