

package com.mycompany.imcproject;
import java.util.Scanner;


public class Imcproject {

    public static void main(String[] args) {     
        double peso, altura, IMC;
        
        
        Scanner entrada = new Scanner(System.in);
            System.out.print("Qual o seu peso (kg)? : ");
            peso = entrada.nextDouble();

        System.out.print("Qual a sua altura (m)?: ");
        altura = entrada.nextDouble();
        
        IMC = peso/(altura*altura);

        if (IMC >= 18.5 && IMC < 25) {
            System.out.println("Seu IMC e de "+ IMC + " e voce esta no peso ideal ");
     
        } else if (IMC < 17) {
            System.out.println("Seu IMC e de "+ IMC + " e voce esta muito abaixo do peso ");
        
        } else if (IMC >= 17 && IMC < 18.5) {
            System.out.println("Seu IMC e de "+ IMC + " e voce esta abaixo do peso ");
        
        } else if (IMC >= 25 && IMC <= 30) {
            System.out.println("Seu IMC e de "+ IMC + " e voce esta com sobrepeso ");
        
        } else if (IMC > 30 && IMC <= 35){
            System.out.println("Seu IMC e de "+ IMC + " e voce esta com obesidade ");
        
        } else if (IMC > 35 && IMC <= 40){
            System.out.println("Seu IMC e de "+ IMC + " e voce esta com obesidade severa ");
        
        } else if (IMC > 40){
            System.out.println("Seu IMC e de "+ IMC + " e voce esta com obesidade morbida ");
        }
    }
}
