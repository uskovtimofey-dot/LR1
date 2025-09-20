package org.example;

public class NumberIdentifier {
    boolean isArabicNumber(String[] expression ) {
        String i=expression[0];
        String j=expression[2];
        boolean iarab= i.matches(".*[0-9].*"); //проверяем на арабские цифры, matches- проверяет соответсвие символа заданному регулярному выражению
        boolean jarab= j.matches(".*[0-9].*");
        return (iarab && jarab);
    }
    boolean isRomanNumber(String[] expression){
        String i=expression[0];
        String j=expression[2];
        boolean iroman= i.matches(".*[IVX].*"); //проверяем на римские цифры
        boolean jroman= j.matches(".*[IVX].*");
        return (iroman && jroman);

    }


}
