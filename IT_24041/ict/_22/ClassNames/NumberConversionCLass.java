package ict._22.ClassNames;

public class NumberConversionCLass {
    public void decimalToBinary(int n) {
        System.out.println("Binary: " + Integer.toBinaryString(n));
    }

    public void decimalToHex(int n) {
        System.out.println("Hexadecimal: " + Integer.toHexString(n));
    }

    public void decimalToOctal(int n) {
        System.out.println("Octal: " + Integer.toOctalString(n));
    }

    public void binaryToDecimal(String bin) {
        System.out.println("Decimal: " + Integer.parseInt(bin, 2));
    }
}
