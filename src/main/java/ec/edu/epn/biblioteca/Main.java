package ec.edu.epn.biblioteca;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Cuenta cuenta=new Cuenta();
//
//        try {
//            cuenta.retirar(-150);
//        }catch(SaldoInsuficienteException e){
//            System.out.println(e.getMessage());
//        }catch (MontoInvalidoException e){
//            System.out.println(e.getMessage());
//        }
//
//        System.out.println(cuenta.getSaldo());

        Scanner sc=new Scanner(System.in);
        while(true){
            try {
                System.out.println("Ingrese su edad: ");
                int edad=Integer.parseInt(sc.nextLine());
                Persona persona=new Persona(edad);
                System.out.println("Registro exitoso");
                System.out.println(persona.getEdad());
                break;
            }catch (EdadInvalidaException e){
                System.out.println(e.getMessage());
            }catch(NumberFormatException e){
                System.out.println("Debe ingresar un numero");
            }
        }
        sc.close();
    }
}