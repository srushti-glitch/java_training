package oopsconcepts;
abstract class Vehicle {
	    abstract void start();
	    abstract void stop();
	}

	class Car extends Vehicle {
	    void start() {
	        System.out.println("Car Started");
	    }

	    void stop() {
	        System.out.println("Car Stopped");
	    }
	}

	class Bike extends Vehicle {
	    void start() {
	        System.out.println("Bike Started");
	    }

	    void stop() {
	        System.out.println("Bike Stopped");
	    }
	}

	public class Abstract_vehicle {
	    public static void main(String[] args) {
	        Vehicle v = new Car();

	        v.start();
	        v.stop();
	    }
	}


