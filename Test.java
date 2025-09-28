public class Test {
    public static void main (String []args) {
        double []p_coef = {5, 6};
        int []p_exp = {1, 2};
        Polynomial p = new Polynomial (p_coef, p_exp);
        double []q_coef = {2, 2};
        int []q_exp = {3, 2};
        Polynomial q = new Polynomial (q_coef, q_exp);
        Polynomial r = new Polynomial();
        Polynomial sum = p.add(q);
        for (int i = 0; i < sum.coefficients.length; i++) {
            System.out.print(""+sum.coefficients[i] + "x^" + sum.exponents[i] + " + ");
        }
        System.out.println();
        Polynomial product = p.multiply(q);
        for (int i = 0; i < product.coefficients.length; i++) {
            System.out.print(""+product.coefficients[i] + "x^" + product.exponents[i] + " + ");
        }
        System.out.println();
    }
}