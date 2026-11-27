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
    static void validationName(String name){
        if(name.isEmpty()){
            System.out.println("O nome deve ser preenchido corretamente:");
        }
    }
    static String validationAge(String age){
        if(age.isEmpty()){
            System.out.println("O nome deve ser preenchido corretamente:");
        }
        return age;
    }
    static String validationTemperature(String temperature){
        if(temperature.isEmpty()){
            System.out.println("O nome deve ser preenchido corretamente:");
        }
        return temperature;
    }
    static String validationOxygenSaturation(String oxygenSaturation){
        if(oxygenSaturation.isEmpty()){
            System.out.println("O nome deve ser preenchido corretamente:");
        }
        return oxygenSaturation;
    }
    static String validationPainClassification(String painClassification){
        if(painClassification.isEmpty()){
            System.out.println("O nome deve ser preenchido corretamente:");
        }
        return painClassification;
    }

    static void priorityClassification(){

    }
}