package ict.24.ClassNames;

public class DivisorMultipleClass {

    public static DivisorMultipleClass instance = new DivisorMultipleClass();

    private DivisorMultipleClass() {}

    public int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    public int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }
}
