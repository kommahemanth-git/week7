class Calculator {

    // Static method for integer power
    public static int powerInt(int num1, int num2) {
        return (int) Math.pow(num1, num2);
    }

    // Static method for double power
    public static double powerDouble(double num1, int num2) {
        return Math.pow(num1, num2);
    }
}

public class Calculatordemo{
    public static void main(String[] args) {

        // Testing powerInt()
        int intResult = Calculator.powerInt(2, 5);
        System.out.println("2^5 = " + intResult);

        // Testing powerDouble()
        double doubleResult = Calculator.powerDouble(2.5, 3);
        System.out.println("2.5^3 = " + doubleResult);
    }
}

