import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Digite o nome do Paciente:");
        String name = validationName(scanner);


        System.out.println("Digite a idade do Paciente");
        String age = validationAge(scanner);

        System.out.println("Digite a temperatura do paciente:");
        String temperature = validationTemperature(scanner);

        System.out.println("Digite a saturação de O₂");
        String oxygenSaturation = validationOxygenSaturation(scanner);

        System.out.println("Classificação de dor (0 a 10)");

        String painClassification = validationPainClassification(scanner);

        String priority = priorityClassification(age, temperature, oxygenSaturation, painClassification);
        showPatient(name, age, temperature, oxygenSaturation, painClassification, priority);

    }

    static String validationName(Scanner scanner) {
        String name = scanner.nextLine();
        while (name.isBlank()) {
            System.out.println("O nome do paciente deve ser preenchido corretamente:");
            name = scanner.nextLine();
        }
        return name;
    }

    static String validationAge(Scanner scanner) {
        String age = scanner.nextLine();
        while (true) {
            try {
                if (age.isBlank()) {
                    System.out.println("A idade do paciente não pode estar em branco. Por favor, informe um valor válido.");
                    age = scanner.nextLine();
                } else {
                    int integerAge = Integer.parseInt(age);
                    if (integerAge <= 0 || integerAge >= 120) {
                        System.out.println("A idade informada é inválida. O valor deve estar compreendido entre 0 e 120 anos.");
                        age = scanner.nextLine();
                        continue;
                    }
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. O campo idade deve conter apenas números inteiros.");
                age = scanner.nextLine();
            }
        }
        return age;
    }

    static String validationTemperature(Scanner scanner) {
        String temperature = scanner.nextLine();
        while (true) {
            try {
                if (temperature.isBlank()) {
                    System.out.println("A temperatura do paciente não pode estar em branco. Por favor, informe um valor válido.");
                    temperature = scanner.nextLine();
                } else {
                    double doubleTemperature = Double.parseDouble(temperature);
                    if (doubleTemperature <= 0 || doubleTemperature >= 45) {
                        System.out.println("A temperatura informada é inválida. O valor deve estar compreendido entre 0 e 50.");
                        temperature = scanner.nextLine();
                        continue;
                    }
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. O campo idade deve conter apenas números inteiros.");
                temperature = scanner.nextLine();
            }
        }
        return temperature;
    }

    static String validationOxygenSaturation(Scanner scanner) {
        String oxygenSaturation = scanner.nextLine();
        while (true) {
            try {
                if (oxygenSaturation.isBlank()) {
                    System.out.println("A saturação de O₂ do paciente não pode estar em branco. Por favor, informe um valor válido.");
                    oxygenSaturation = scanner.nextLine();
                } else {
                    int doubleTemperature = Integer.parseInt(oxygenSaturation);
                    if (doubleTemperature <= 0 || doubleTemperature > 100) {
                        System.out.println("A saturação de O₂ informada é inválida. O valor deve estar compreendido entre 0 e 100.");
                        oxygenSaturation = scanner.nextLine();
                        continue;
                    }
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. O campo idade deve conter apenas números inteiros.");
                oxygenSaturation = scanner.nextLine();
            }
        }
        return oxygenSaturation;
    }

    static String validationPainClassification(Scanner scanner) {
        String painClassification = scanner.nextLine();
        while (true) {
            try {
                if (painClassification.isBlank()) {
                    System.out.println("A Classificação de dor do paciente não pode estar em branco. Por favor, informe um valor válido.");
                    painClassification = scanner.nextLine();
                } else {
                    int integerPainClassification = Integer.parseInt(painClassification);
                    if (integerPainClassification <= 0 || integerPainClassification >= 45) {
                        System.out.println("A Classificação de dor é inválida. O valor deve estar compreendido entre 0 e 10.");
                        painClassification = scanner.nextLine();
                        continue;
                    }
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. O campo idade deve conter apenas números inteiros.");
                painClassification = scanner.nextLine();
            }
        }
        return painClassification;
    }

    static String priorityClassification(String age, String temperature, String oxygenSaturation, String painClassification) {
        String priority = "";
        int integerAge = Integer.parseInt(age);
        double doubleTemperature = Double.parseDouble(temperature);
        int integerOxygenSaturation = Integer.parseInt(oxygenSaturation);
        int integerPainClassification = Integer.parseInt(painClassification);

        if ((integerAge > 65 && integerOxygenSaturation <= 92) || integerOxygenSaturation <= 89 ||
                integerPainClassification == 10 || doubleTemperature >= 40) {
            priority = "Alta Prioridade";
        } else if (integerOxygenSaturation <= 94 || (doubleTemperature >= 38 && doubleTemperature <= 39.9) ||
                (integerPainClassification >= 6 && integerPainClassification <= 9) || integerAge > 65) {
            priority = "Média Prioridade";
        } else if (doubleTemperature >= 35 && doubleTemperature <= 37.9 && integerPainClassification <= 5) {
            priority = "Baixa Prioridade";
        }
        return priority;
    }

    static void showPatient(String name, String age, String temperature, String oxygenSaturation, String painClassification, String priority) {
        System.out.println("================================================");
        System.out.println("NOME: " + name);
        System.out.println("IDADE: " + age);
        System.out.println("TEMPERATURA: " + temperature);
        System.out.println("saturação de O₂: " + oxygenSaturation + "%");
        System.out.println("CLASSIFICAÇÃO DE DOR: " + painClassification);
        System.out.println("PRIORIDADE: " + priority);
        System.out.println("================================================");
    }
}

