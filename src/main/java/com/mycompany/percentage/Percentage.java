/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentage;

 
public class Percentage {

    public static void main(String[] args) {
     double number1 = 2.0;
     double number2 = 5.0;
     
     computePercent(number1,number2);
     computePercent(number2,number1);
     
     
    }
    public static void computePercent(double num1,double num2){ 
        double percentage =(num1/ num2) *100;
                System.out.println(num1 + "is"+ percentage +"of" + num2);
    }}
