import java.util.Scanner;
public class PC002 {

    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        int n= scanner.nextInt();
        int[] array= new int[n];
        for(int i = 0; i<n;i++){
            array[i]= scanner.nextInt();
        }
        scanner.close();
        long move= 0; //estava a usar int, e tive de ir ao chat para ver o porque do resultado errado
        int prev= array[0];
        for(int i=1; i <n;i++){
            if(array[i]<prev){
                move+=(long)prev-array[i];
            }
            else{
                prev=array[i];
            }
        }
        System.out.println(move);
    }
}