package Calculadora;

import javax.swing.*;

public class Calculator {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();
        calculator.menu();

    }

    private int showMenu(){
        return Integer.parseInt(
                JOptionPane.showInputDialog("""
                        === CALCULADORA ===
                        1.- SUMA
                        2.- RESTA
                        3.- MULTIPLICACION
                        4.- DIVISION
                        0.- SALIR
                        """));
    }

    private double takeFirstNumer(){
        return Integer.parseInt(JOptionPane.showInputDialog("Digite el primer valor numerico"));
    }

    private double takeSecondNumer(){
        return Integer.parseInt(JOptionPane.showInputDialog("Digite el segundo valor numerico"));
    }

    public void menu(){
        int opc;
        do{
            opc = showMenu();
            if(opc != 0){
                double a = takeFirstNumer();
                double b = takeSecondNumer();
                switch (opc){
                    case 1: JOptionPane.showMessageDialog(null, "Resultado: " + a + " + " + b + " = " + add(a, b));
                        break;
                    case 2: JOptionPane.showMessageDialog(null, "Resultado: " + a + " * " + b + " = " + sub(a, b));
                        break;
                    case 3: JOptionPane.showMessageDialog(null, "Resultado: " + a + " / " + b + " = " + mul(a, b));
                        break;
                    case 4: JOptionPane.showMessageDialog(null, "Resultado: " + a + " / " + b + " = " + div(a, b));
                        break;
                }
            }
        }while(opc != 0);
    }

    private double add(double a, double b){
        return a+b;
    }

    private double sub(double a, double b){
        return a-b;
    }

    private double mul(double a, double b){
        return a*b;
    }

    private double div(double a, double b){
        return a/b;
    }
}
