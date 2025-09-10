package calculadora;

public class Calculadora {
    
    public double subtração(double a, double b) {
        return a - b;
    }
    
    public double multiplicação(double a, double b) {
        return a * b;
    }
    
    public double divisão(double a, double b) throws illegalArgumentException {
        if (b == 0) {
            throw new illegalArgumentException("Divisão por zero não permitida");
        }
        return a / b;
    }
    
    public double potenciação(double base, double expoente) {
        return Math.pow(base, expoente);
    }
}