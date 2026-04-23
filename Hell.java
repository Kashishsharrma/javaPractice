 public class Hell{
    public static void main(String[] args) {
        String name= "Spongebob";
        System.out.printf("Hello %s\n", name);

        //[width]
        //0=zero padding
        //number=right justified padding
        //negative number=left justified padding
        int id1=1;
        int id2=34;
        int id3=456;
        System.out.printf("%04d\n", id1); //04:-zeroes will be padded until the number becomes 4 digit
        System.out.printf("%4d\n", id2); //4(a positive number)=only space will be padded, not zeroes
        System.out.printf("%-4d\n", id3);//above it is right justified, negative will make it left justified
  }
 }
 //printf() is a method used to format output
 // %[flags][width][.precison][specifier-character]
 // String=%s, Char=%c, int= %d, double=%f, boolean=%b
 // %.1f will display only 1 number after a decimal, it sets the precision 
 
 // +=ouputs a plus, eg: %+.1f
 // ,=comma grouping sepearator, eg:%,.1f, output will give commas in numbers
 // ( = negative numbers are enclosed in (),  eg: %(.1f, output of -5=(5)
 // space=display a minus if negative, space if positive, eg:% .1f

 