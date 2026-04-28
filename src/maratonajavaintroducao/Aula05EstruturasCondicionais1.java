package maratonajavaintroducao;

public class Aula05EstruturasCondicionais1 {
    public static void main(String[] args) {
        int idade = 15;
        boolean isAutorizadoComprarBebidaAlcoolica = idade >= 18;
        // !
        if(!isAutorizadoComprarBebidaAlcoolica != false) {
            System.out.println("Autorizado a compra de bebida alcoólica");
        }else{
            System.out.println("Nao Autorizado a compra de bebida alcoólica");
         if(idade >=18){
            System.out.println("Dentro do if");
        }
         if(10 > 5){
            System.out.println("Dentro do if");
        }
         boolean c = false;
         if(c = true){
            System.out.println("Dentro do if");
            }

        }
    }
}
