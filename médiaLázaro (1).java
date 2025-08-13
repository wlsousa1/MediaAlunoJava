import java.util.InputMismatchException;
import java.util.Scanner;

class Aluno {
    private String nome;
    private double nota1;
    private double nota2;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    public void exibirMedia() {
        System.out.println("A média do aluno " + nome + " é: " + calcularMedia());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            Aluno aluno = new Aluno();

            System.out.print("Digite o nome do aluno: ");
            aluno.setNome(sc.nextLine());

            try {
                System.out.print("Digite a primeira nota: ");
                aluno.setNota1(sc.nextDouble());

                System.out.print("Digite a segunda nota: ");
                aluno.setNota2(sc.nextDouble());

                aluno.exibirMedia();

            } catch (InputMismatchException e) {
                System.out.println("Erro: você deve digitar um número válido para as notas.");
                sc.nextLine(); 
                continue;
            }

            
            System.out.print("Deseja continuar? (S/N): ");
            sc.nextLine(); 
            String resposta = sc.nextLine();

            if (resposta.equalsIgnoreCase("N")) {
                continuar = false;
                System.out.println("Encerrando o programa.");
            }
        }

        sc.close();
    }
}
