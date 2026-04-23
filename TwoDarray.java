public class TwoDarray {
    public static void main(String[] args){
        // 2D array= an array where each element is an array
        //          useful for storing a matrix of data

        char [][] keypad={{'1','2','3'},
                          {'4','5','6'},
                          {'7','8','9'},
                          {'*','0','#'}};

        for(char[] row : keypad){
            for(char number:row){
                System.out.print(number +" ");
            }
            System.out.println();
        }
    }
}
