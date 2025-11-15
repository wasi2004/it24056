package ict.24.ClassNames;

public class NumberConversionClass {

    public static NumberConversionClass instance = new NumberConversionClass();

    private NumberConversionClass() {}

    public String decToBin(int n) {
        return Integer.toBinaryString(n);
    }

    public String decToHex(int n) {
        return Integer.toHexString(n).toUpperCase();
    }

    public String decToOct(int n) {
        return Integer.toOctalString(n);
    }

    public int binToDec(String bin) {
        return Integer.parseInt(bin, 2);
    }

    public int hexToDec(String hex) {
        return Integer.parseInt(hex, 16);
    }

    public int octToDec(String oct) {
        return Integer.parseInt(oct, 8);
    }
}
