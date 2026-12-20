package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;
	
	/*
	 * Returns a new copy of arr without trailing zeros (minimum length is 1).
	 */
	private static double[] trim(double[] arr) {
		int lastNonZero = arr.length - 1;
		while (lastNonZero > 0 && arr[lastNonZero] == 0.0) {
			lastNonZero--;
		}
		double[] trimmed = new double[lastNonZero + 1];
		for (int i = 0; i <= lastNonZero; i++) {
			trimmed[i] = arr[i];
		}
		return trimmed;
	}

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[] {0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = trim(coefficients);
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.coefficients.length - 1;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > this.coefficients.length - 1){
			return 0.0;
		}
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n < this.coefficients.length){
			this.coefficients[n] = c;
			if (c == 0.0 && n == this.coefficients.length - 1){
				this.coefficients = trim(this.coefficients);
			}
		}

		else if (c != 0.0){
			double[] expanded = new double[n+1];
			for (int i=0; i<this.coefficients.length; i++){
				expanded[i] = this.coefficients[i];
			}
			expanded[n] = c;
			this.coefficients = expanded;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxLen = Math.max(this.coefficients.length, polynomial.coefficients.length);
		double[] sum = new double [maxLen];
		for(int i = 0; i<maxLen; i++){
			sum[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(sum);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0.0) {
			return new Polynomial();
		}
		double[] multi = new double[this.coefficients.length];
		for (int i = 0; i<this.coefficients.length; i++){
			multi[i] = a * this.coefficients[i];
		}
		return new Polynomial(multi);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		if (x == 0.0){
			return this.coefficients[0];
		}
		for(int i = 0; i<this.coefficients.length; i++){
			result = result + Math.pow(x,i) * (this.coefficients[i]);
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.getDegree() == 0) {
			return new Polynomial();
		}
		double[] derive = new double[this.coefficients.length-1];
		for(int i=0; i<this.coefficients.length - 1; i++){
			derive[i] = this.getCoefficient(i+1) * (i+1);
		}
		return new Polynomial(derive);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial derive1 = this.getFirstDerivation();
		Polynomial derive2 = derive1.getFirstDerivation();

		if(derive1.computePolynomial(x) == 0 && derive2.computePolynomial(x) != 0){
			return true;
		}
		return false;
	}
}
