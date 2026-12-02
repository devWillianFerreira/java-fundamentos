import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = 1_500_000_000;
        int b = 1_500_000_000;
        int c = 1_500_000_000;

        long media = ((long) a +b+c) /3;
        System.out.println(media);

        System.out.println("Digite o nome do Paciente:");
        String name = readString(scanner, "O nome do paciente deve ser preenchido corretamente:");

        System.out.println("Digite a idade do Paciente");
        int age = readInt(scanner, "A idade informada é inválida. O valor deve estar compreendido entre 1 e 120 anos.", 1, 120);

        System.out.println("Digite a temperatura do paciente:");
         double temperature = readDouble(scanner, "A temperatura informada é inválida. O valor deve estar compreendido entre 0 e 50.", 0, 50);

        System.out.println("Digite a saturação de O₂");
        int oxygenSaturation = readInt(scanner, "A saturação de O₂ informada é inválida. O valor deve estar compreendido entre 1 e 100.", 1, 100);

        System.out.println("Classificação de dor (0 a 10)");
        int painClassification = readInt(scanner, "A Classificação de dor é inválida. O valor deve estar compreendido entre 0 e 10.", 0,10);

        String priority = priorityClassification(age, temperature, oxygenSaturation, painClassification);
        showPatient(name, age, temperature, oxygenSaturation, painClassification, priority);

    }

    static String readString(Scanner scanner, String message) {
        String name = scanner.nextLine().trim();
        while (name.isBlank()) {
            System.out.println(message);
            name = scanner.nextLine().trim();
        }
        return name;
    }

    static int readInt(Scanner scanner, String message, int min, int max){
        String value= scanner.nextLine();
        int intValue;
        while(true){
            try{
                if(value.isBlank()){
                    System.out.println("O campo não pode estar vazio. Por favor, informe um valor.");
                    value= scanner.nextLine();
                }else {
                    intValue= Integer.parseInt(value);
                    if(intValue < min || intValue > max){
                        System.out.println(message);
                        value= scanner.nextLine();
                        continue;
                    }
                    break;
                }
            }catch (NumberFormatException e){
                System.out.println("Entrada inválida. Verifique os dados informados e tente novamente.");
                value= scanner.nextLine();
            }
        }
        return intValue;
    }

    static double readDouble(Scanner scanner, String message, double min, double max){
        String value= scanner.nextLine().trim();
        double doubleValue;
        while(true){
            try{
                if(value.isBlank()){
                    System.out.println("O campo não pode estar vazio. Por favor, informe um valor.");
                    value= scanner.nextLine().trim();
                }else {
                    doubleValue= Double.parseDouble(value.replace(",", "."));
                    if(doubleValue < min || doubleValue > max){
                        System.out.println(message);
                        value= scanner.nextLine().trim();
                        continue;
                    }
                    break;
                }
            }catch (NumberFormatException e){
                System.out.println("Entrada inválida. Verifique os dados informados e tente novamente.");
                value= scanner.nextLine().trim();
            }
        }
        return doubleValue;
    }


    static String priorityClassification(int age, double temperature, int oxygenSaturation, int painClassification) {
        String priority = "";


        if ((age > 65 && oxygenSaturation <= 92) || oxygenSaturation <= 89 ||
                painClassification == 10 || (temperature >= 40 || temperature < 34)) {
            priority = "Alta Prioridade";
        } else if (oxygenSaturation <= 94 || temperature >= 34 && temperature < 35 || temperature >= 38 || painClassification >= 6 && painClassification <= 9 || age > 65) {
            priority = "Média Prioridade";
        }
        else {
            priority = "Baixa Prioridade";
        }
        return priority;
    }

    static void showPatient(String name, int age, double temperature, int oxygenSaturation, int painClassification, String priority) {
        System.out.println("================================================");
        System.out.println("NOME: " + name);
        System.out.println("IDADE: " + age);
        System.out.println("TEMPERATURA: " + temperature + "°C");
        System.out.println("saturação de O₂: " + oxygenSaturation + "%");
        System.out.println("CLASSIFICAÇÃO DE DOR: " + painClassification);
        System.out.println("PRIORIDADE: " + priority);
        System.out.println("================================================");
    }
}
