import java.util.Scanner;
import java.io.*;

public class Polynomial {
    // fields
    double []coefficients;
    int []exponents;

    //methods
    public Polynomial () {
        coefficients = new double[0];
        exponents = new int[0];
    }
    public Polynomial (double []coefficients, int []exponents) {
        this.coefficients = coefficients;
        for (int i = 0; i < coefficients.length; i++) {
            this.coefficients[i] = coefficients[i];
        }
        this.exponents = exponents;
        for (int i = 0; i < exponents.length; i++) {
            this.exponents[i] = exponents[i];
        }
    }

    public Polynomial (File f) throws FileNotFoundException {
        Scanner input = new Scanner (f);
        String polynomial_string = input.nextLine();
        String []terms = polynomial_string.split("(?=[-+])");
        /*for (String term: terms) {
            System.out.println(term);
        }*/
        this.coefficients = new double[terms.length];
        this.exponents = new int[terms.length];
        for (int term = 0; term < terms.length; term++) {
            String coefficient = "";
            String exponent = "0";
            int i = 0;
            for (; i < terms[term].length() && terms[term].charAt(i) != 'x'; i++) {
                coefficient+= terms[term].charAt(i);
            }
            if (i == terms[term].length()) { // ie no x-value
                this.coefficients[term] = Double.parseDouble(coefficient);
                this.exponents[term] = 0;
            } else {
                i++;
                for (; i < terms[term].length(); i++) {
                    exponent += terms[term].charAt(i);
                }
                if (exponent == "0")
                    exponent = "1";
                this.coefficients[term] = Double.parseDouble(coefficient);
                this.exponents[term] = Integer.parseInt(exponent);
            }
        }
        input.close();
    }

    // returns the number of unique exponents in p1 and p2
    public int uniqueExponents (Polynomial p2) {
        String numbers = "";
        for (int i: this.exponents) {
            if (numbers.indexOf(""+i+"/") == -1) {
                numbers = numbers + ""+i+"/";
            }
        }
        for (int i: p2.exponents) {
            if (numbers.indexOf(""+i+"/") == -1) {
                numbers = numbers + ""+i+"/";
            }
        }
        return numbers.split("/").length;
    }

    public int index (int[]array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public Polynomial add(Polynomial p2) {
        Polynomial result = new Polynomial(new double[this.uniqueExponents(p2)], new int[this.uniqueExponents(p2)]);
        int unfilled_slot = 0;
        for (int i = 0; i < this.exponents.length; i++) {
            int current_exponent = this.exponents[i];
            if (index(result.exponents, current_exponent) == -1) {
                result.exponents[unfilled_slot] = current_exponent;
                result.coefficients[unfilled_slot] = this.coefficients[i];
                unfilled_slot++;
            } else {
                result.coefficients[index(result.exponents, current_exponent)] += this.coefficients[i];
            }
        }
        for (int i = 0; i < p2.exponents.length; i++) {
            int current_exponent = p2.exponents[i];
            if (index(result.exponents, current_exponent) == -1) {
                result.exponents[unfilled_slot] = current_exponent;
                result.coefficients[unfilled_slot] = p2.coefficients[i];
                unfilled_slot++;
            } else {
                result.coefficients[index(result.exponents, current_exponent)] += p2.coefficients[i];
            }
        }
        return result;
    }

    public double evaluate (double x) {
       double result = 0;
       for (int i = 0; i < this.coefficients.length; i++) {
           result += this.coefficients[i]*Math.pow(x, this.exponents[i]);
       }
       return result;
    }

    public boolean hasRoot (double x) {
        return evaluate(x) == 0;
    }

    public Polynomial multiply (Polynomial p2) {
        Polynomial result = new Polynomial();
        for (int i = 0; i < this.coefficients.length; i++) {
            for (int j = 0; j < p2.coefficients.length; j++) {
                System.out.printf("multiplying %f with %f\n", this.coefficients[i], p2.coefficients[j]);
                double []single_coefficient = {this.coefficients[i]*p2.coefficients[j]};
                int []single_exponent = {this.exponents[i]+p2.exponents[j]};
                Polynomial single_polynomial = new Polynomial(single_coefficient, single_exponent);
                result = result.add(single_polynomial);
            }
        }
        return result;
    }

    void saveToFile(String name) throws IOException {
        String result = "";
        for (int i = 0; i < this.coefficients.length; i++) {
            if (this.coefficients[i] > 0 && i > 0) {
                result += "+";
            }
            result += ""+this.coefficients[i];
            if (this.exponents[i] != 0) {
                result += "x"+this.exponents[i];
            }
        }
        System.out.println(result);
        FileWriter output = new FileWriter (name);
        output.write(result);
        output.close();
    }
}