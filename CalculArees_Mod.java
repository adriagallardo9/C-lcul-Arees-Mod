import java.util.Scanner;

public class CalculArees_Mod {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String figura;

        do {
            System.out.println("De quina figura vols calcular l'àrea?");
            System.out.println("Tens les següents opcions: triangle, quadrat, rectangle, trapezi, rombe, paral·lelogram o cercle.");
            System.out.println("Per acabar el programa: FI");
            figura = s.nextLine();

            if (!figura.equals("FI")) {
                calcularArea(figura, s);
            }

        } while (!figura.equals("FI"));

        s.close();
    }

    public static void calcularArea(String figura, Scanner s) {
        switch (figura.toLowerCase()) {
            case "triangle":
                areaTriangle(s);
                break;
            case "cercle":
                areaCercle(s);
                break;
            case "trapezi":
                areaTrapezi(s);
                break;
            case "rombe":
                areaRombe(s);
                break;
            default:
                System.out.println("Figura no reconeguda. Torna-ho a provar.");
        }
    }

    public static void areaTriangle(Scanner s) {
        System.out.print("Introdueix la base: ");
        double base = s.nextDouble();
        System.out.print("Introdueix l'altura: ");
        double altura = s.nextDouble();
        double area = (base * altura) / 2;
        System.out.println("L'àrea de la teva figura és " + area);
        s.nextLine();
    }

    public static void areaCercle(Scanner s) {
        System.out.print("Quin és el radi del cercle? ");
        double radi = s.nextDouble();
        double area = Math.PI * radi * radi;
        System.out.println("L'àrea de la teva figura és " + area);
        s.nextLine();
    }

    public static void areaTrapezi(Scanner s) {
        System.out.print("Introdueix la base major: ");
        double baseMajor = s.nextDouble();
        System.out.print("Introdueix la base menor: ");
        double baseMenor = s.nextDouble();
        System.out.print("Introdueix l'altura: ");
        double altura = s.nextDouble();
        double area = ((baseMajor + baseMenor) * altura) / 2;
        System.out.println("L'àrea de la teva figura és " + area);
        s.nextLine();
    }

    public static void areaRombe(Scanner s) {
        System.out.print("Introdueix la diagonal major: ");
        double diagMajor = s.nextDouble();
        System.out.print("Introdueix la diagonal menor: ");
        double diagMenor = s.nextDouble();
        double area = (diagMajor * diagMenor) / 2;
        System.out.println("L'àrea de la teva figura és " + area);
        s.nextLine();
    }
}