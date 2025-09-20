package org.example;

public class RomanCalcs extends Calculations{

    public void addition(String a, String b) {
        converttoRoman(String.valueOf(Integer.parseInt(a)+Integer.parseInt(b)));
    }
    public void multiplication(String a, String b) {
        converttoRoman(String.valueOf(Integer.parseInt(a)*Integer.parseInt(b)));
    }

    public void substraction(String a, String b) {
        if(Integer.parseInt(a)-Integer.parseInt(b)<0){ //проверка неположительного результата
            System.out.println("Неположительный результат");
        }
        else{
            converttoRoman(String.valueOf(Integer.valueOf(a)-Integer.valueOf(b)));}
    }

    public void division(String a, String b) {
        if(Integer.valueOf(b)==0){
            System.out.println("На ноль делить нельзя");
        }
        else{
            converttoRoman(String.valueOf(Integer.valueOf(a)/Integer.valueOf(b)));}
    }

    public static void converttoRoman(String res) {
        int obj= Integer.valueOf(res);
        String Roman = "";
        while(obj!=0){  //цикл для перевода обратнов римское значения проверяем на промежуткaх от большего к меньшему и уменьяшем число
            if(obj==100){
                Roman+="C";
                obj-=100;
            }
            if(90<=obj && obj<100){
                Roman+="XC";
                obj-=90;
            }
            if(50<=obj && obj<90){
                Roman+="L";
                obj-=50;
            }
            if(40<=obj && obj<50) {
                Roman += "XL";
                obj -= 40;
            }
            if(10<=obj && obj<40) {
                Roman += "X";
                obj -= 10;
            }
            if(obj==9){
                Roman+="IX";
                obj-=9;
            }
            if(5<=obj&& obj<9) {
                Roman += "V";
                obj -= 5;
            }
            if(obj==4) {
                Roman += "IV";
                obj -= 4;
            }
            if (obj >= 1 && obj < 4){
                Roman += "I";
                obj-=1;
            }
        }
        System.out.println(Roman); //вывод значения
    }
}
