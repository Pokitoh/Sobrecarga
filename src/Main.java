public class Main {

    public static void main(String[] args) {

        Calculadora calc = new Calculadora();

        System.out.println("Suma (2 parámetros): "
                + calc.sumar(10, 5));

        System.out.println("Suma (3 parámetros): "
                + calc.sumar(10, 5, 2));

        System.out.println("Resta (2 parámetros): "
                + calc.restar(10, 5));

        System.out.println("Resta (3 parámetros): "
                + calc.restar(10, 5, 2));

        System.out.println("Multiplicación (2 parámetros): "
                + calc.multiplicar(10, 5));

        System.out.println("Multiplicación (3 parámetros): "
                + calc.multiplicar(10, 5, 2));

        System.out.println("División: "
                + calc.dividir(10, 5));
    }
}