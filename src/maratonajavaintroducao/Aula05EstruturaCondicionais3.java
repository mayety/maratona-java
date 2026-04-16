package maratonajavaintroducao;

public class Aula05EstruturaCondicionais3{
    public static void main(String[] args) {
        // Doar se salario for > 5000
        double salario = 3000;
        String mensagemDoar = "Eu vou doar 500 paro o DevDojo";
        String mensagemNaoDoar = "Ainda nao tenho condiçoes de doar, mas vou ter!";
        //(condiçao) ? verdadeiro : falso
        String resultado = salario > 5000 ? mensagemDoar : mensagemNaoDoar;

            System.out.println(resultado);


    }
}
