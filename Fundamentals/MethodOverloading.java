public class MethodOverloading {

    // addNumbers is a method ( Function ).
    static int addNumbers(int x, int y) {
        return x + y;
    }

    static int addNumbers(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        int firstMethodResult = addNumbers(1,2);
        System.out.println("This is the result of 2 numbers method : " + firstMethodResult);

        int secondMethodResult = addNumbers(1,2, 3);
        System.out.println("This is the result of 2 numbers method : " + secondMethodResult);

    }
}
