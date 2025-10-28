public class Fraction
{
    private int numerator;
    private int denominator;
    private int wholePart;


    public Fraction(int numerator, int denominator)
    {
        if (denominator == 0)
            throw new IllegalArgumentException("Знаменатель не может быть нулем");


        this.numerator = numerator;
        this.denominator = denominator;
        this.wholePart = 0;

        normalizeFraction();
    }


    private void normalizeFraction()
    {

        if (Math.abs(numerator) >= Math.abs(denominator))
        {
            wholePart = numerator / denominator;
            numerator = numerator % denominator;


            if (numerator < 0)
                numerator = Math.abs(numerator);

        }
        else
            wholePart = 0;
        simplify();
    }

    private void simplify()
    {
        int gcd = findGCD(Math.abs(numerator), Math.abs(denominator));
        numerator /= gcd;
        denominator /= gcd;
    }

    // Нахождение наибольшего общего делителя (НОД)
    private int findGCD(int a, int b)
    {
        while (b != 0)
        {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public Fraction add(Fraction other)
    {
        int commonDenominator = this.denominator * other.denominator;
        int newNumerator = (this.numerator * other.denominator) +
                (other.numerator * this.denominator);

        return new Fraction(newNumerator, commonDenominator);
    }

    public Fraction subtract(Fraction other)
    {
        int commonDenominator = this.denominator * other.denominator;
        int newNumerator = (this.numerator * other.denominator) -
                (other.numerator * this.denominator);

        return new Fraction(newNumerator, commonDenominator);
    }

    public Fraction multiply(Fraction other)
    {
        int newNumerator = this.numerator * other.numerator;
        int newDenominator = this.denominator * other.denominator;

        return new Fraction(newNumerator, newDenominator);
    }

    public Fraction divide(Fraction other)
    {
        if (other.numerator == 0)
        {
            throw new ArithmeticException("Деление на нулевую дробь");
        }

        int newNumerator = this.numerator * other.denominator;
        int newDenominator = this.denominator * other.numerator;

        return new Fraction(newNumerator, newDenominator);
    }


    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    public int getWholePart() {
        return wholePart;
    }


    public boolean isImproper()
    {
        return wholePart != 0;
    }


    public double toDecimal()
    {
        double value = (double) numerator / denominator;
        if (wholePart != 0)
            value = wholePart + (numerator > 0 ? value : -value);

        return value;
    }


    @Override
    public String toString()
    {
        if (wholePart != 0)
        {
            if (numerator == 0)
                return String.valueOf(wholePart);
            else
                return wholePart + " " + Math.abs(numerator) + "/" + denominator;

        }
        else
        {
            if (numerator == 0)
                return "0";
            else
                return numerator + "/" + denominator;

        }
    }
}