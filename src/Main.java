class Main{
    public static void main(String []args){

        Calculator calculator =new Calculator();
        calculator.add(5.7);
        calculator.add(2);
        calculator.add(2.4);
        calculator.add(5.4);
        calculator.divide(3.2);
        System.out.println(calculator.getRezultat());
        CalculatorPlus calculatorPlus=new CalculatorPlus(9);
        calculatorPlus.sqrtCalc();
        System.out.println(calculatorPlus.getRezultat());
    }
}