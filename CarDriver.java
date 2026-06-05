class Car{
	String name;
	String brand;
	
	Car(String name, String brand){
		this.name = name;
		this.brand = brand;
	}
	
	void displayCar(){
		System.out.println("my favorite car is " + name + " of the " + brand + " brand");
	}
}

public class CarDriver{
	public static void main(String[] args){
		Car carOne = new Car("Highlander", "Toyata");
		Car carTwo = new Car("Sonata", "Hyundai");
		
		carOne.displayCar();
		carTwo.displayCar();
	}
}
