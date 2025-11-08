package ict._22.ClassNames;

public class MainCLass {
    public static void main(String[] args) {
       
        SumCLass sumObj = new SumCLass();
        sumObj.sumSeries();

        System.out.println();

       
        DivisorMultipleCLass dmObj = new DivisorMultipleCLass();
        dmObj.printGcdLcm(12, 18);

        System.out.println();

      
        NumberConversionCLass ncObj = new NumberConversionCLass();
        ncObj.decimalToBinary(21);
        ncObj.decimalToHex(21);
        ncObj.decimalToOctal(21);
        ncObj.binaryToDecimal("11001");

        System.out.println();

        
        CustomPrintCLass cpObj = new CustomPrintCLass();
        cpObj.pr("Hello World from CustomPrintCLass!");
    }
}
