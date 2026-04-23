public class varargs {
    //varargs=allow a method to accept a varying # of argumets
    //          makes methods more flexible, no need for overloaded methods
    //          java will pack the arguments into an array
    //          ...(ellipses)
    //          for example, if we have to add some number , we have to create different methods using ob=verloading and that leads us to create so many methods, instead we use varargs 

    public static void main(String[] args) {
        System.out.println("the sum is: " + add(1,2,3,4,5,6));
        System.out.println("the avaerage is: " +average(2,5,3,4,5,6));
    }
    //... these three dots or ellipses create an array that packs all the arguments
    static int add(int... numbers){ 

        int sum=0;
        for (int number: numbers){
            sum+=number;
        }
        return sum;
    }
    static double average(double... numbers){
        double sum=0;
        if (numbers.length==0){
            return 0;
        }
        for(double number: numbers){
            sum+=number;
        }
        return sum/numbers.length;
    }
}
