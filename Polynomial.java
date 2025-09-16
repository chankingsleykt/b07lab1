public class Polynomial {
    // fields
    double []coefficients;

    //methods
    public Polynomial () {
        coefficients = new double[1];
        coefficients[0] = 0;
    }
    public Polynomial (double []array) {
        coefficients = new double[array.length];
        for (int i = 0; i < array.length; i++) {
            coefficients[i] = array[i];
        }
    }

    public Polynomial add(Polynomial p2) {
        int longer = Math.max(coefficients.length, p2.coefficients.length);
        int shorter = Math.min(coefficients.length, p2.coefficients.length);
        double []result_coefficients = new double[Math.max(coefficients.length, p2.coefficients.length)];
        for (int i = 0; i < shorter; i++) {
            result_coefficients[i] = coefficients[i] + p2.coefficients[i];
        }
        if (p2.coefficients.length > coefficients.length) {
            for (int i = shorter; i < longer; i++) {
                result_coefficients[i] = p2.coefficients[i];
            }
        } else {
            for (int i = shorter; i < longer; i++) {
                result_coefficients[i] = coefficients[i];
            }
        }
        return new Polynomial(result_coefficients);
    }

    public double evaluate (double x) {
       double result = 0;
       for (int i = 0; i < coefficients.length; i++) {
           result += coefficients[i]*Math.pow(x, i);
       }
       return result;
    }

    public boolean hasRoot (double x) {
        return evaluate(x) == 0;
    }
}