
package jonasbrothers;

import java.util.Scanner;


public class JonasBrothers {

    
    public static void menuInterativo(Scanner read){
        int escolha;
        System.out.printf("\n\n\n\n     || MENU LOCADORA||     \n(1)escolha 1\n(2)escolha 2\n(3)escolha3\n<:");
        escolha = read.nextInt();
        switch(escolha){
            case 1 -> {
            }
            case 2 -> {
            }
            case 3 -> {
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        String loginRegistrado = "joaoBB";
        String senhaRegistrada = "123321";
        boolean loginCorreto = false;
        int e = 0;
        
        do{
            System.out.printf("Login:");
            String login = read.nextLine();
            System.out.printf("Password:");
            String password = read.nextLine();
            if((login == null ? loginRegistrado != null : !login.equals(loginRegistrado)) || (password == null ? senhaRegistrada != null : !password.equals(senhaRegistrada))){
                e++;
                System.out.printf("\nLogin ou senha informado incorreto, tentativas restantes: %d\n", 3 - e);
                
            }
            else{
                loginCorreto = true;
                e = 3;
            }
           
        } while (e != 3);
        
        if (loginCorreto == true){
            System.out.println("Bem vindo ao sistema!!");
            menuInterativo(read);
        }
        else{
            System.out.println("Tentativas esgotadas, tente novamente mais tarde!");
        }
        
        
        
        
        
        
        
    }
    
}
