class ComplexNumber {

    private double real;
    private double imag;

    public ComplexNumber(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public double re() {
        return real;
    }

    public double imag() {
        return imag;
    }

    public boolean equals(ComplexNumber number) {
        return this.real == number.real && this.imag == number.imag;
    }

    public String toString() {
        if (imag >= 0)
            return real + " + " + imag + "i";
        else
            return real + " - " + (-imag) + "i";
    }

    public ComplexNumber conjugate() {
        return new ComplexNumber(real, -imag);
    }

    public double abs() {
        return Math.sqrt(real * real + imag * imag);
    }

    public ComplexNumber add(ComplexNumber number) {
        return new ComplexNumber(real + number.real, imag + number.imag);
    }

    public ComplexNumber sub(ComplexNumber number) {
        return new ComplexNumber(real - number.real, imag - number.imag);
    }

    public ComplexNumber mult(ComplexNumber number) {
        return new ComplexNumber(
                real * number.real - imag * number.imag,
                real * number.imag + imag * number.real
        );
    }
}

public class Main {

    public static void main(String[] args) {

        ComplexNumber c1 = new ComplexNumber(3, 4);
        ComplexNumber c2 = new ComplexNumber(1, 2);

        System.out.println("C1 = " + c1);
        System.out.println("C2 = " + c2);

        System.out.println("Addition = " + c1.add(c2));
        System.out.println("Subtraction = " + c1.sub(c2));
        System.out.println("Multiplication = " + c1.mult(c2));
        System.out.println("Conjugate = " + c1.conjugate());
        System.out.println("Absolute value = " + c1.abs());
        System.out.println("Equals? " + c1.equals(c2));
    }
}
