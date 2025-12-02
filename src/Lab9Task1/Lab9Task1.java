package Lab9Task1;

class NullPointerExample {
    public static void makeNullError() {
        String word = null;
        word.length();
    }
}

class Task1 {
    public static void main(String[] args) {
        try {
            NullPointerExample.makeNullError();
        } catch (NullPointerException e) {
            System.out.println("A NullPointerException happened!");
            e.printStackTrace();
            System.out.println(e.toString());
        }
    }
}