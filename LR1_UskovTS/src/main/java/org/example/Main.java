package org.example;

//Лбараторная номер 1 Усков Тимофей Э-13м-25
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        RomanCalcs c1= new RomanCalcs();
        RomanCalcs c2= new RomanCalcs();
        System.out.println(c1.equals(c2));
        System.out.println("Введите выражение через Enter"); //функция ввода значений выражения
        Scanner vvod= new Scanner(System. in);
        String[] arr=new String[3];// создаем массив в котором будет храниться наше выражение
        for(int i=0; i<3; i++){
            arr[i]= vvod.nextLine();
        }
        NumberIdentifier num = new NumberIdentifier();
        ArabicCalcs a=new ArabicCalcs();
        if(num.isArabicNumber(arr)){
            switch(arr[1]){
                case("+"):
                    a.addition(arr[0], arr[2]);
                    break;
                case("-"):
                    a.substraction(arr[0], arr[2]);
                    break;
                case("*"):
                    a.multiplication(arr[0],arr[2]);
                    break;
                case("/"):
                    a.division(arr[0], arr[2]);
                    break;
                default:
                    System.out.println("Неверный оператор");
            }
        }
        else if(num.isRomanNumber(arr)){
            String arabicfromromannum1=Calculations.ConverttoArab(arr[0]); //переводим из римских чисел в арабские и записываем в переменую
            String arabicfromromannum2=Calculations.ConverttoArab(arr[2]);
            RomanCalcs r = new RomanCalcs();
            switch(arr[1]){ //проверка на оператор
                case("+"):
                    r.addition(arabicfromromannum1, arabicfromromannum2);
                    break;
                case("-"):
                    r.substraction(arabicfromromannum1, arabicfromromannum2);
                    break;
                case("*"):
                    r.multiplication(arabicfromromannum1,arabicfromromannum2);
                    break;
                case("/"):
                    r.division(arabicfromromannum1, arabicfromromannum2);
                    break;
                default:
                    System.out.println("Неверный оператор");
            }
        }
        else{
            System.out.print("Неверный формат данных ddddd");
        }
    }
}