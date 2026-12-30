
package demo;

public class CompoundInterest {

    public double calculateAmount(double p, double r, int t) {
        return p * Math.pow(1 + r / 100, t);
    }

    public double calculateCI(double p, double r, int t) {
        double amount = calculateAmount(p, r, t);
        return amount - p;
    }
}
