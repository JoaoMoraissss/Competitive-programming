import java.util.Scanner;
public class PCCF1 {
 public static void main(String[] args)  {
    Scanner scanner = new Scanner(System.in);
    int t= scanner.nextInt();

    while( t>0){
        int num= scanner.nextInt();
        int x =scanner.nextInt();
        int firstClosed= num;// pos da primeira door fechada
        int lastClosed = -1; //pos da ultima door fechada

        for (int i = 0; i< num; i++){
            int door = scanner.nextInt();
            if (door==1){
                firstClosed=Math.min(firstClosed, i);
                lastClosed= Math.max(lastClosed, i);

            }            
        }
        
        if (x >= lastClosed - firstClosed + 1) {
            System.out.println("YES");
        } 
        else {
            System.out.println("NO");
        }
        t=t-1;
    }

    scanner.close();
}
}