package maratonajavaintroducao;

public class Aula02TiposPrimitivos {
    public static void main(String[] args) {
        //int, double, float, char, byte, short, long, boolean
        int idade = 25;
        long numeroGrande = 100000;
        double salarioDouble = 2000;
        double salarioFloat = 2500;
        byte idadeByte = 97;
        short idadeShort = 26;
        boolean verdadeiro = true;
        boolean falso = false;
        char caractere = '\u0041';
        String nome = "Goku";


        System.out.println("A idade é "+ idade+" anos");
        System.out.println(falso);
        System.out.println("char" +caractere);
        System.out.println("Oi meu nome é "+nome);
        System.out.println("Eu tenho "+idade+" anos");
        System.out.println("Minha força é " + numeroGrande+"sou muito forte");
        System.out.println("Isso que eu digo é "+ true);
        System.out.println("Recebo mensalmente o salario de "+salarioFloat+ "para poder lutar pelo mundo");
        System.out.println("Nao gosto muito de lutar, isso é "+ false);


    }
}
