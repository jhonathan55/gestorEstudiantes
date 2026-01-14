package gestorestudiantes.services;

import java.util.ArrayList;
import java.util.Scanner;

import gestorestudiantes.model.Estudiante;

public class EstudianteService {

    private final ArrayList<Estudiante> estudiantes=new ArrayList<>();
    private final Scanner scanner=new Scanner(System.in);

    public void ingresarEstudiantes(){
       int cantidad;
       while(true){
         System.out.println("Ingrese la cantidad de estudiantes a registrar:");
         try {
            String entrada=scanner.nextLine();
            cantidad=Integer.parseInt(entrada);
            if(cantidad>0){
               break;
            }else{
               System.out.println("Por favor, ingrese un número entero positivo.");
            }
         } catch (NumberFormatException e) {
            // TODO: handle exception
            System.out.println("Entrada inválida. Por favor, ingrese un número entero. "+e.getMessage());
         }
       }

       for (int i = 0; i < cantidad; i++) {
           System.out.println("--- Ingresando datos del estudiante " + (i + 1) + " ---");
           String nombre;
           while (true) {
               System.out.println("Ingrese el nombre del estudiante:");
               nombre = scanner.nextLine().trim();
                if (!nombre.isEmpty()) {
                    break;
                }else{
                    System.out.println("El nombre no puede estar vacío. Por favor, intente de nuevo.");
                }
           }

           int edad=pedirEdad("Ingrese la edad del estudiante (10-100):",10,100);
           double nota=pedirNota("Ingrese la nota del estudiante (1.0-7.0):",1.0,7.0);
           estudiantes.add(new Estudiante(nombre, edad, nota));
       }    
    }

    private int pedirEdad(String mensaje,int min, int max){
        int valor;
        while (true) {
            System.out.println(mensaje);
            try {
                String entrada=scanner.nextLine();
                valor=Integer.parseInt(entrada);
                if(valor>=min && valor<=max){
                    return valor;
                }else{
                    System.out.println("Por favor, ingrese un número entre "+min+" y "+max+".");
                }
            } catch (NumberFormatException e) {
                // TODO: handle exception
                System.out.println("Entrada inválida. Por favor, ingrese un número entero. "+e.getMessage());
            }
        }
    } 

    private double pedirNota(String mensaje,double min, double max){
        double valor;
        while (true) {
            System.out.println(mensaje);
            try {
                String entrada=scanner.nextLine();
                valor=Double.parseDouble(entrada);
                if(valor>=min && valor<=max){
                    return valor;
                }else{
                    System.out.println("Por favor, ingrese un número entre "+min+" y "+max+".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número decimal válido. "+e.getMessage());
            }
        }
    }


    public void mostrarTodos(){
        if(estudiantes.isEmpty()){
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        System.out.println("----- Lista de Estudiantes -----");
        for (Estudiante estudiante : estudiantes) {
            estudiante.mostrarInfo();
        }
    }

    public void mostrarAprobados(){
        if(estudiantes.isEmpty()){
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        System.out.println("----- Estudiantes Aprobados -----");
        boolean hayAprobados=false;
        for (Estudiante estudiante : estudiantes) {
            if(estudiante.isAprobado()){
                estudiante.mostrarInfo();
                hayAprobados=true;
            }
        }
        if(!hayAprobados){
            System.out.println("No hay estudiantes aprobados.");
        }
    }
     


}
