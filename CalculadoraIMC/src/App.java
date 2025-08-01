import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        var scanner = new Scanner(System.in);

        System.out.println("Informe sua altura:");
        double altura = scanner.nextDouble();

        System.out.println("Informe seu peso:");
        double peso = scanner.nextDouble();

        double imc = peso / (altura * altura);

        if (imc < 18.5) {
            System.out.printf("Seu IMC é %.2f. Você está abaixo do peso. \n", imc);
        } else if (imc < 24.9) {
            System.out.printf("Seu IMC é %.2f. Você está no peso ideal. \n", imc);
        } else if (imc < 29.9) {
            System.out.printf("Seu IMC é %.2f. Você está acima do peso. \n", imc);
        } else if (imc < 34.9) {
            System.out.printf("Seu IMC é %.2f. Você está com obesidade grau I. \n", imc);
        } else if (imc < 39.9) {
            System.out.printf("Seu IMC é %.2f. Você está com obesidade grau II (Severa). \n", imc);
        } else {
            System.out.printf("Seu IMC é %.2f. Você está com obesidade grau III (Mórbida). \n", imc);
        }

        scanner.close();    
    }
}
