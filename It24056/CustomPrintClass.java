package ict.24.ClassNames;

public class CustomPrintClass {

    public static CustomPrintClass instance = new CustomPrintClass();

    private CustomPrintClass() {}

    public void pr(String msg) {
        System.out.println(msg);
    }
}
