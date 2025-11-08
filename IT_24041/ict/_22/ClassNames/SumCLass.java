package ict._22.ClassNames;

public class SumCLass {
    public void sumSeries() {
        double sum = 0.0;
        double num = 1.0;

        do {
            sum += num;
            num -= 0.1;
        } while (num >= 0.1);

        System.out.println("Sum of series: " + sum);
    }
}
