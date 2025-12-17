import java.util.Scanner;
public class PC004 {   
    
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        int numero= scanner.nextInt();
        System.out.println(Zeros(numero));
    }

    public static int Zeros(int numero){
        if (numero<5) {
            return 0;
        }
        return numero/5 + Zeros(numero/5); // Dividi por 5 porque cada zero no final vem de um fator 10 e cada 10 é formado por 2×5

    }
    
}
