package org.example;

public abstract class Calculations {
    public static String ConverttoArab(String a) {// переводим в араьбские цифры римские
        String romannum = a;
        String num="";
        switch (romannum) {
            case ("I"):
                num = "1";
                break;
            case ("II"):
                num = "2";
                break;
            case ("III"):
                num = "3";
                break;
            case ("IV"):
                num = "4";
                break;
            case ("V"):
                num = "5";
                break;
            case ("VI"):
                num = "6";
                break;
            case ("VII"):
                num = "7";
                break;
            case ("VIII"):
                num = "8";
                break;
            case ("IX"):
                num = "9";
                break;
            case ("X"):
                num = "10";
                break;
        }
        return num;
    }

    public abstract void  addition(String a, String b); //наследование

    public abstract void  substraction(String a, String b);

    public abstract void  multiplication(String a, String b);


    public abstract void division(String a, String b);

}
