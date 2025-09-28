import java.io.*;

public class Driver {
    public static void main (String []args) throws FileNotFoundException, IOException {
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
        File f = new File("polynomial_string.txt");
        Polynomial file_nomial = new Polynomial(f);
        for (int i = 0; i < file_nomial.coefficients.length; i++) {
            System.out.print(""+file_nomial.coefficients[i] + "x^" + file_nomial.exponents[i]);
            if (i != file_nomial.coefficients.length-1) {
                System.out.print("+ ");
            }
        }
        System.out.println();

        file_nomial.saveToFile("product.txt");
    }
}