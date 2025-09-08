import java.util.Scanner;

public class CalculadoraMediaPonderada {

    String nomeAluno;
    double nota1;
    double nota2;
    double nota3;
    double pesoNota1;
    double pesoNota2;
    double pesoNota3;
    double resultadoMedia;

    public void obterNotas(){
        Scanner leitorString = new Scanner(System.in);
        Scanner leitordouble = new Scanner(System.in);

        System.out.println("Qual é o seu nome? ");
        nomeAluno = leitorString.nextLine();

        System.out.println("Informe sua primeira nota;");
        System.out.print("1° NOTA: ");
        nota1 = leitordouble.nextDouble();

        System.out.println("Informe sua segunda nota;");
        System.out.print("2° NOTA: ");
        nota2 = leitordouble.nextDouble();

        System.out.println("Informe sua terceira nota;");
        System.out.print("3° NOTA: ");
        nota3 = leitordouble.nextDouble();

        System.out.println("Informe o peso da 1° NOTA: ");
        System.out.print("PESO DA 1° NOTA: ");
        pesoNota1 = leitordouble.nextDouble();

        System.out.println("Informe o peso da 2° NOTA: ");
        System.out.print("PESO DA 2° NOTA: ");
        pesoNota2 = leitordouble.nextDouble();

        System.out.println("Informe o peso da 3° NOTA: ");
        System.out.print("PESO DA 3° NOTA: ");
        pesoNota3 = leitordouble.nextDouble();

        calcularMedia();

    }

    public void calcularMedia(){

        double somaNotasVersusPeso = (nota1 * pesoNota1 + nota2 * pesoNota2 + nota3 * pesoNota3);

        double somaPesoDasNotas = pesoNota1 + pesoNota2 + pesoNota3;

        resultadoMedia = somaNotasVersusPeso / somaPesoDasNotas;


        exibirMedia();
    }

    public void exibirMedia(){
        System.out.println("A média ponderada do(a) aluno(a) " + nomeAluno + " é: " + resultadoMedia);

    }
}
