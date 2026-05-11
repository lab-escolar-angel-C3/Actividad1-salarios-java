package salarios;

import java.util.Scanner;

public class salarios {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double ISR = 0.10;

        System.out.println("Ingresa tu nombre:");
        String nombre = sc.nextLine();

        System.out.println("Ingresa tus horas trabajadas:");
        int horasTrabajadas = sc.nextInt();

        System.out.println("Ingresa tu tarifa por hora:");
        double tarifaPorHora = sc.nextDouble();

        double salarioBruto = horasTrabajadas * tarifaPorHora;
        double salarioFinal = salarioBruto - (salarioBruto * ISR);
        double isrMonto = salarioBruto * ISR;

        System.out.println("Nombre: " + nombre);
        System.out.println("Salario Bruto: " + String.format("%.2f", salarioBruto));
        System.out.println("ISR: 10%");
        System.out.println("Salario Final: " + String.format("%.2f", salarioFinal));

        sc.close();
    }

}
