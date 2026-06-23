import java.util.Scanner;

class Calculadora {

    public int soma(int a, int b) {
        return a + b;
    }

    public int divisao(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Não é possível dividir por zero");
        }
        return a / b;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        System.out.println("=== CALCULADORA ===");

        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();

        System.out.println("\nResultados:");
        System.out.println("Soma = " + calc.soma(a, b));

        try {
            System.out.println("Divisão = " + calc.divisao(a, b));
        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        sc.close();
    }
}