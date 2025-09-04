import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el radio del círculo:");
        double radio = scanner.nextDouble();
        Figura circulo = new Circulo(radio);
        System.out.println(circulo);
        System.out.printf("Área: %.2f%n", circulo.calcularArea());
        System.out.printf("Perímetro: %.2f%n%n", circulo.calcularPerimetro());

        System.out.println("Ingrese la base del triángulo:");
        double base = scanner.nextDouble();
        System.out.println("Ingrese la altura del triángulo:");
        double altura = scanner.nextDouble();
        System.out.println("Ingrese el primer lado del triángulo:");
        double lado1 = scanner.nextDouble();
        System.out.println("Ingrese el segundo lado del triángulo:");
        double lado2 = scanner.nextDouble();
        System.out.println("Ingrese el tercer lado del triángulo:");
        double lado3 = scanner.nextDouble();
        Figura triangulo = new Triangulo(base, altura, lado1, lado2, lado3);
        System.out.println(triangulo);
        System.out.printf("Área: %.2f%n", triangulo.calcularArea());
        System.out.printf("Perímetro: %.2f%n%n", triangulo.calcularPerimetro());

        System.out.println("Ingrese el lado del cuadrado:");
        double lado = scanner.nextDouble();
        Figura cuadrado = new Cuadrado(lado);
        System.out.println(cuadrado);
        System.out.printf("Área: %.2f%n", cuadrado.calcularArea());
        System.out.printf("Perímetro: %.2f%n", cuadrado.calcularPerimetro());

        scanner.close();
    }
}