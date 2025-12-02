package Lab9Task2;

class UseFinally {
    public static void generateExcepiton(int what) {
        int t;
        int numbers[] = new int[2];
        System.out.println("Input value " + what);
        try{
            switch (what){
                case 0:
                    t = 10/what; break;
                case 1:
                    numbers[4] = 4; break;
                case 2:
            }}
        catch (ArithmeticException e){
            System.out.println("You cannot divide by zero");}
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("There is no such index in the array");}
        finally {
            System.out.println("These code will always be used");}}}

class FinallyDemo{
    public static void main(String[] args) {
        for(int i = 0; i < 3; i++){
            UseFinally.generateExcepiton(i);
            System.out.println();
        }
    }
}


