public class oop {
    public static void main(String[] args) {
        //object=an entity that holds data(attributes)
        //       and can perform actions(methods)
        //       it is a reference data type
        Car car1=new Car("Ford", "mustang", 2030);  //created a class in this folder and accessing it here
        System.out.println(car1.make); // . accesses that class
        car1.start();
        System.out.println(car1.model);
        //constructor=a special method to initialize objects. you can pass arguments
        //            to a constructor and set up initial values
        //            initialized in the other file and used here using dot 
    

        // overloaded constructors:
        // allow a class to have multiple constructors with different parameter lists and enable objects to be initialized in various ways
    }

}
