import java.util.Scanner;
import java.time.Year;

public class ListaPOOI {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Muda a questão que vai rodar
        exercicio01(scanner);
        scanner.close();
    }

    public static void exercicio01(Scanner scanner) {
        System.out.print("Velocidade do carro (Km/h): ");
        double velocidade = scanner.nextDouble();
        if (velocidade > 80) {
            double multa = (velocidade - 80) * 5;
            System.out.printf("Você foi multado! Valor: R$%.2f\n", multa);
        } else {
            System.out.println("Dentro do limite de velocidade.");
        }
    }

    public static void exercicio02(Scanner scanner) {
        System.out.print("Ano de nascimento: ");
        int ano = scanner.nextInt();
        int idade = Year.now().getValue() - ano;
        System.out.println("Idade: " + idade + " anos.");
        if (idade >= 16) {
            System.out.println("Você pode votar.");
        } else {
            System.out.println("Você ainda não pode votar.");
        }
    }

    public static void exercicio03(Scanner scanner) {
        System.out.print("Nome do aluno: ");
        scanner.nextLine();
        String nome = scanner.nextLine();
        System.out.print("Nota 1: ");
        double n1 = scanner.nextDouble();
        System.out.print("Nota 2: ");
        double n2 = scanner.nextDouble();

        double media = (n1 + n2) / 2;
        System.out.printf("A média de %s é %.1f\n", nome, media);

        if (media > 7.0) {
            System.out.println("Bom aproveitamento!");
        } else {
            System.out.println("Aproveitamento abaixo do esperado.");
        }
    }

    public static void exercicio04(Scanner scanner) {
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        if (numero % 2 == 0) {
            System.out.println("O número é PAR.");
        } else {
            System.out.println("O número é ÍMPAR.");
        }
    }

    public static void exercicio05(Scanner scanner) {
        System.out.print("Digite um ano: ");
        int ano = scanner.nextInt();
        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println(ano + " é um ano BISSEXTO.");
        } else {
            System.out.println(ano + " NÃO é um ano BISSEXTO.");
        }
    }

    public static void exercicio06(Scanner scanner) {
        System.out.print("Ano de nascimento do rapaz: ");
        int ano = scanner.nextInt();
        int idade = Year.now().getValue() - ano;

        if (idade < 18) {
            System.out.println("Faltam " + (18 - idade) + " anos para o alistamento.");
        } else if (idade > 18) {
            System.out.println("Já se passaram " + (idade - 18) + " anos do alistamento.");
        } else {
            System.out.println("É o ano do seu alistamento!");
        }
    }

    public static void exercicio07(Scanner scanner) {
        System.out.print("Nome: ");
        scanner.nextLine();
        String nome = scanner.nextLine();
        System.out.print("Sexo (M/F): ");
        char sexo = scanner.next().toUpperCase().charAt(0);
        System.out.print("Valor das compras: R$");
        double valor = scanner.nextDouble();

        double desconto = (sexo == 'F') ? 0.13 : 0.08;
        double valorFinal = valor - (valor * desconto);

        System.out.printf("Preço final para %s: R$%.2f\n", nome, valorFinal);
    }

    public static void exercicio08(Scanner scanner) {
        System.out.print("Distância da viagem em Km: ");
        double km = scanner.nextDouble();
        double preco = (km <= 200) ? km * 0.50 : km * 0.45;
        System.out.printf("Preço da passagem: R$%.2f\n", preco);
    }

    public static void exercicio09(Scanner scanner) {
        System.out.print("Segmento 1: ");
        double a = scanner.nextDouble();
        System.out.print("Segmento 2: ");
        double b = scanner.nextDouble();
        System.out.print("Segmento 3: ");
        double c = scanner.nextDouble();

        if (a < b + c && b < a + c && c < a + b) {
            System.out.print("É possível formar um triângulo ");
            if (a == b && b == c) {
                System.out.println("EQUILÁTERO.");
            } else if (a != b && b != c && a != c) {
                System.out.println("ESCALENO.");
            } else {
                System.out.println("ISÓSCELES.");
            }
        } else {
            System.out.println("NÃO é possível formar um triângulo.");
        }
    }

    public static void exercicio10(Scanner scanner) {
        System.out.print("Largura (m): ");
        double largura = scanner.nextDouble();
        System.out.print("Comprimento (m): ");
        double comprimento = scanner.nextDouble();

        double area = largura * comprimento;
        System.out.println("Área: " + area + "m²");

        if (area < 100) {
            System.out.println("TERRENO POPULAR");
        } else if (area <= 500) {
            System.out.println("TERRENO MASTER");
        } else {
            System.out.println("TERRENO VIP");
        }
    }

    public static void exercicio11(Scanner scanner) {
        System.out.print("Nome do funcionário: ");
        scanner.nextLine();
        String nome = scanner.nextLine();
        System.out.print("Salário atual: R$");
        double salario = scanner.nextDouble();
        System.out.print("Anos de empresa: ");
        int anos = scanner.nextInt();

        double aumento = 0;
        if (anos <= 3) {
            aumento = 0.03;
        } else if (anos < 10) {
            aumento = 0.125;
        } else {
            aumento = 0.20;
        }

        double novoSalario = salario + (salario * aumento);
        System.out.printf("Novo salário de %s: R$%.2f\n", nome, novoSalario);
    }

    public static void exercicio12() {
        for (int i = 6; i <= 11; i++) {
            System.out.print(i + " ");
        }
        System.out.println("Acabou!");
    }

    public static void exercicio13() {
        for (int i = 10; i >= 3; i--) {
            System.out.print(i + " ");
        }
        System.out.println("Acabou!");
    }

    public static void exercicio14() {
        for (int i = 0; i <= 18; i += 3) {
            System.out.print(i + " ");
        }
        System.out.println("Acabou!");
    }

    public static void exercicio15() {
        for (int i = 100; i >= 0; i -= 5) {
            System.out.print(i + " ");
        }
        System.out.println("Acabou!");
    }

    public static void exercicio16() {
        for (int i = 30; i >= 1; i--) {
            if (i % 4 == 0) {
                System.out.print("[" + i + "] ");
            } else {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void exercicio17e18(Scanner scanner) {
        System.out.print("Primeiro Valor: ");
        int inicio = scanner.nextInt();
        System.out.print("Último Valor: ");
        int fim = scanner.nextInt();
        System.out.print("Incremento: ");
        int inc = Math.abs(scanner.nextInt());

        System.out.print("Contagem: ");
        if (inicio <= fim) {
            for (int i = inicio; i <= fim; i += inc) {
                System.out.print(i + " ");
            }
        } else {
            for (int i = inicio; i >= fim; i -= inc) {
                System.out.print(i + " ");
            }
        }
        System.out.println("Acabou!");
    }

    public static void exercicio19() {
        int soma = 0;
        for (int i = 6; i <= 100; i += 2) {
            soma += i;
        }
        System.out.println("Soma total: " + soma);
    }

    public static void exercicio20() {
        int soma = 0;
        for (int i = 500; i >= 0; i -= 50) {
            soma += i;
        }
        System.out.println("Soma total: " + soma);
    }

    public static void exercicio21(Scanner scanner) {
        int soma = 0;
        for (int i = 1; i <= 7; i++) {
            System.out.print("Digite o " + i + "º número: ");
            soma += scanner.nextInt();
        }
        System.out.println("O somatório é: " + soma);
    }

    public static void exercicio22(Scanner scanner) {
        System.out.print("Primeiro termo da PA: ");
        int termo = scanner.nextInt();
        System.out.print("Razão da PA: ");
        int razao = scanner.nextInt();

        int soma = 0;
        System.out.print("PA: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(termo + " ");
            soma += termo;
            termo += razao;
        }
        System.out.println("\nA soma dos valores é: " + soma);
    }
}