import static java.lang.Math.sqrt;

public class CalculatorPlus extends Calculator{

    public CalculatorPlus(double rezultat) {
        super(rezultat);
    }

    public CalculatorPlus() {

    }
    public void sqrtCalc()
    {
        this.rezultat=sqrt(this.rezultat);
    }

}
