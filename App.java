public class App {

    public static void main(String[] args) {
        System.out.println("Teste Operações Básicas (10 e 2):");
        double[] ops = operacoesBasicas(10, 2);
        System.out.printf("Soma: %.2f | Sub: %.2f | Mult: %.2f | Div: %.2f%n", ops[0], ops[1], ops[2], ops[3]);

        System.out.println("\nTeste INSS (Salário: 3000):");
        System.out.println("Desconto INSS: " + calcularINSS(3000));

        System.out.println("\nTeste IRPF (Salário: 4000):");
        System.out.println("Desconto IRPF: " + calcularIRPF(4000));

        System.out.println("\nTeste Conversor de Idade (400 dias):");
        int[] idade = converterIdadeEmDias(400);
        System.out.printf("%d anos, %d meses e %d dias%n", idade[0], idade[1], idade[2]);
    }

    /*
    Exercício 01: Operações Básicas
    Um array com soma, subtração, multiplicação e divisão
     */
    public static double[] operacoesBasicas(double a, double b) {
        double soma = a + b;
        double subtracao = a - b;
        double multiplicacao = a * b;
        double divisao = (b != 0) ? (a / b) : 0; 

        return new double[]{soma, subtracao, multiplicacao, divisao};
    }

    /*
    Exercício 02: Cálculo de INSS
    Aplica o desconto correspondente sobre o salário total.
     */
    public static double calcularINSS(double salario) {
        if (salario <= 1412.00) {
            return salario * 0.075;
        } else if (salario <= 2666.68) {
            return salario * 0.09;
        } else if (salario <= 4000.03) {
            return salario * 0.12;
        } else if (salario <= 7786.02) {
            return salario * 0.14;
        } else {

            return 7786.02 * 0.14; 
        }
    }

    /*
    Exercício 03: Cálculo de IRPF
    Aplica o desconto correspondente sobre o salário total.
     */
    public static double calcularIRPF(double salario) {
        if (salario <= 2259.20) {
            return 0.0; // Isento
        } else if (salario <= 2826.65) {
            return salario * 0.075;
        } else if (salario <= 3751.05) {
            return salario * 0.15;
        } else if (salario <= 4664.68) {
            return salario * 0.2255;
        } else {
            return salario * 0.275;
        }
    }

    /**
    Exercício 04: Conversor de Idade
    Converte o total de dias em anos, meses e dias.
     */
    public static int[] converterIdadeEmDias(int totalDias) {
        int anos = totalDias / 365;
        int restoDiasDepoisDosAnos = totalDias % 365;
        
        int meses = restoDiasDepoisDosAnos / 30;
        int dias = restoDiasDepoisDosAnos % 30;
        
        return new int[]{anos, meses, dias};
    }
}