import java.util.Scanner;

public class Main {
    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int option;
        GeometricForm geometricForm = null;
        while (true) {
            System.out.println("Escolha a formula geométrica para calcular a área: ");
            System.out.println("1- Quadrado ");
            System.out.println("2-Retangulo ");
            System.out.println("3-Circulo ");
            System.out.println("4- sair do programa  ");
            option = scanner.nextInt();
            if(option == 1){
                 geometricForm = createSquare();}
            else if(option == 2) {
                geometricForm =  createRectangle();}
             if(option == 3){
                 geometricForm =  createCircle();}
             else if(option == 4){
                break;
             }else {
                 System.out.println("opção inválida ");
             }

            System.out.println("O resultado do calculo da área foi de " + geometricForm.getArea());

        }
    }

    private static GeometricForm createSquare() {
        System.out.println("informe os tamanho dos lados: ");
        double side = scanner.nextDouble();
        return new Square(side);

    }

    private static GeometricForm createRectangle() {
        System.out.println("informe a base : ");
        double height = scanner.nextDouble();
        System.out.println("informe a altura : ");
        double base = scanner.nextDouble();
        return new Rectangle(height, base);
    }
    private static GeometricForm createCircle() {
        System.out.println("informe o raio : ");
        double radius = scanner.nextDouble();
        return new Circle(radius);
    }
}