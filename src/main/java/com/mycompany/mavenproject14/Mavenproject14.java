

package com.mycompany.mavenproject14;

import javax.swing.JOptionPane;

 
public class Mavenproject14 {

    public static void main(String[] args) {
       // crear dos variables 
       int x = 19;
       int y = 11;
       int a = 20;
       int b = 10;
       String nombre = "fernando";
       String apodo = "fernando";
       String abreviado = "fercho";
       String usuario = "paula";
       String contrasena = "lapuercapusounhuevo";
       JOptionPane.showMessageDialog(null, "bienvenido");
       
       
       String usuario2 = JOptionPane.showInputDialog(null, "ingrese usuario");
       String contrasena2 = JOptionPane.showInputDialog(null, "ingrese contraseña ");
        
        
        System.out.println(nombre == apodo);
        System.out.println(nombre == abreviado);
        System.out.println(y < x);
        System.out.println(y > x);
        System.out.println(y <= x);
        System.out.println(y >= x);
        System.out.println(y == x);
        System.out.println(y < x && a < b);
        System.out.println(y > a  && x < b);
        System.out.println(b < x || a < y);
        System.out.println(a > y && a == b || y > b);
        
        if (usuario.equals(usuario2) && contrasena.equals(contrasena2)){
            JOptionPane.showMessageDialog(null, "has ingresado al sistema");
        } 
        else {
           JOptionPane.showMessageDialog(null, "acceso denegado");
        }
        
         
    }
}
