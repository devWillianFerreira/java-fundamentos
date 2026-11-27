import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Digite o nome do Paciente:");
        String name= scanner.nextLine();

        System.out.println("Digite a idade do Paciente");
        int age= scanner.nextInt();

        System.out.println("Digite a temperatura do paciente:");
        double temperature= scanner.nextDouble();

        System.out.println("Digite a saturação de O₂");
        int oxygenSaturation= scanner.nextInt();

        System.out.println("Classificação de dor (0 a 10)");
        int painClassification= scanner.nextInt();
    }
}