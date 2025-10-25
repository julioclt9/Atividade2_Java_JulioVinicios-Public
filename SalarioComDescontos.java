public class SalarioComDescontos {
    public static void main(String[] args) {
        double valorHora = 25.0;
        double horasTrabalhadas = 160;

        double salarioBruto = valorHora * horasTrabalhadas;

        double descontoIR = salarioBruto * 0.11;
        double descontoINSS = salarioBruto * 0.08;
        double descontoSindicato = salarioBruto * 0.05;

        double salarioLiquido = salarioBruto - (descontoIR + descontoINSS + descontoSindicato);

        System.out.println("Salário bruto: R$ " + salarioBruto);
        System.out.println("Desconto INSS: R$ " + descontoINSS);
        System.out.println("Desconto sindicato: R$ " + descontoSindicato);
        System.out.println("Salário líquido: R$ " + salarioLiquido);
    }
}