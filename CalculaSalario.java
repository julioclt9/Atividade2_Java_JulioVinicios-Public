public class CalculaSalario {
    public static void main(String[] args) {
        double valorHora = 25.0;
        double horasTrabalhadas = 160;

        double salario = valorHora * horasTrabalhadas;

        System.out.println("Você trabalhou " + horasTrabalhadas + " horas neste mês.");
        System.out.println("Seu salário total é: R$ " + salario);
    }
}