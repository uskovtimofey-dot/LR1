package org.example;


public class ArabicCalcs extends Calculations {
    public  void addition(String a, String b) {
        System.out.println(Integer.valueOf(a)+Integer.valueOf(b)); //перевод в числовой формат и сложение, с последующим переводом в строковое значение и вывож
    }

    public void substraction(String a, String b) {
        System.out.println(Integer.parseInt(a)-Integer.valueOf(b));
    }

    public void division(String a, String b) {
        if(Integer.valueOf(b)==0){ //проверка деления на 0
            System.out.println("На ноль делить нельзя");
        }
        else{
            System.out.println(Integer.valueOf(a)/Integer.valueOf(b));}

    }

    public void multiplication(String a, String b) {
        System.out.println(Integer.valueOf(a)*Integer.valueOf(b));
    }
}

