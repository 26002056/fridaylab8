/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentage2;

import java.util.Scanner;
public class Percentage2 {

    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       
       System.out.println("enter the first number");
       double number1 =input.nextDouble();
       
       System.out.println("enter the second number");
       double number2 =input.nextDouble();
    }
    public static void computePercent(double num1 ,double num2){
        double percentage =(num1/num2) *100;
        System.out.println(num1 + "is" + percentage +"of" + num2);
    }
}
