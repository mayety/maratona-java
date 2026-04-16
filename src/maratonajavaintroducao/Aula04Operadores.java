package maratonajavaintroducao;

public class Aula04Operadores {
    public static void main(String[] args) {
        int numero1 = 5;
        int numero2 = 10;
        int resultado = numero1 + numero2;
        System.out.println("O resultado da soma é " + resultado);

        resultado = numero1 - numero2;
        System.out.println("O resultado da subtração é " + resultado);

        resultado = numero1 * numero2;
        System.out.println("O resultado da multiplicação é " + resultado);

        resultado = numero1 / numero2;
        System.out.println("O resultado da divisão é " + resultado);

        resultado = numero1 % numero2;
        System.out.println("O resultado do módulo é " + resultado);

        int rest = 20 % 2;
        System.out.println("O resultado do módulo é " + rest);

       // < > <= >= == !=
        //sempre vao retornar um boolean
        boolean isDezMaiorQueVinte = 10 > 20;
        boolean isDezMenorQueVinte = 10 < 20;
        boolean isDezIgualAVinte = 10 == 20;
        boolean isDezDiferenteDeVinte = 10 != 20;
        boolean isDezMaiorOuIgualAVinte = 10 >= 20;
        boolean isDezMenorOuIgualAVinte = 10 <= 20;
        System.out.println("10 é maior que 20? " + isDezMaiorQueVinte);
        System.out.println("10 é menor que 20? " + isDezMenorQueVinte);
        System.out.println("10 é igual a 20? " + isDezIgualAVinte);
        System.out.println("10 é diferente de 20? " + isDezDiferenteDeVinte);
        System.out.println("10 é maior ou igual a 20? " + isDezMaiorOuIgualAVinte);
        System.out.println("10 é menor ou igual a 20? " + isDezMaiorOuIgualAVinte);

        double valorTotalContaCorrente = 200;
        double valorTotalContaPoupanca = 10000;
        float valorPlaystationCinco = 5000;
        boolean isPlaystationCincoCompravel = valorTotalContaCorrente > valorPlaystationCinco || valorTotalContaPoupanca > valorPlaystationCinco;
        System.out.println("isPlaystationCincoCompravel" + isPlaystationCincoCompravel);

// = += -= *= /= %=
        int contador = 0;
        double bonus = 1000;
        bonus = bonus + 1800;
        bonus += 1000; //2800
        bonus -= 1000; //1800
        bonus *= 2; //3600
        bonus /= 2; //1800
        bonus %= 2; //0
        System.out.println(bonus);

        //++ --
        int contar = 0;
        contar += 1; //contar = contar + 1
        contar ++; //contar = contar + 1
        contar --; //contar = contar - 1
        ++contar;
        --contar;
        System.out.println("Contar: " + contar);
    }

}
