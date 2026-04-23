public class Car {
    String make;
    String model;
    int year=2025;
    double price=5800000.99;
    boolean isRunning=false;

    Car(String make, String model, int year){
        this.make=make;
        this.model=model;
        this.year=year;
    }

    void start(){
        isRunning=true;
        System.out.println("You started the engine");
    }
    void stop(){
        isRunning=false;
        System.out.println("yYou stop the engine.");
    }
    void drive(){
        System.out.println("You drive the "+ this.model);
    }
    void brake(){
        System.out.println("You brake the "+ this.model);
    }
}
