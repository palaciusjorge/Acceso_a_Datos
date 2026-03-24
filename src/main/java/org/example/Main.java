package org.example;

import org.example.dao.CursoDAO;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CursoDAO dao = new CursoDAO();

        int opcion;

        do{
            System.out.println("----------LISTA DE OPCIONES----------");
            System.out.println("1. Crear curso");
            System.out.println("2. Consultar cursos");
            System.out.println("3. Actualizar profesor");
            System.out.println("4. Eliminar curso");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del curso: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese el nombre del profesor: ");
                    String profesor = sc.nextLine();
                    System.out.print("Ingrese los creditos del curso: ");
                    int creditos = sc.nextInt();
                    sc.nextLine();

                    dao.crearCurso(new org.example.model.Curso(0, nombre, profesor, creditos));
                    break;
                case 2:
                    dao.consultarCursos().forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Ingrese el ID del curso a actualizar: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese el nuevo nombre del profesor: ");
                    String nuevoProfesor = sc.nextLine();
                    dao.actualizarProfesor(id, nuevoProfesor);
                    break;
                case 4:
                    System.out.print("Ingrese el ID del curso a eliminar: ");
                    int idEliminar = sc.nextInt();
                    sc.nextLine();
                    dao.eliminarCurso(idEliminar);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
            }

        }while (opcion != 0);

        sc.close();
    }
}