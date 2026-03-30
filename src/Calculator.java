public class Calculator {

    protected double rezultat =0;

    public Calculator(double rezultat){
        this.rezultat=rezultat;
    }

    public Calculator(){
        this.rezultat=0;
    }

    public void add(double parametru) {
        rezultat+=parametru;
    }
    public void divide(double parametru) {
        if(parametru==0){
            throw new IllegalArgumentException("Impartirea laa 0 este nedefinita!");
        }
        this.rezultat/=parametru;
    }

    public void multiply(double parametru) {
        rezultat*=parametru;
    }

    public void substract(double parametru) {
        rezultat-=parametru;
    }

    public double getRezultat() {
        return rezultat;
    }
}