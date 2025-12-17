import java.util.*;

public class PC007 {
    // há exercicios que não passa com o scanner e sim com o fastscanner
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        int n= scanner.nextInt();
        int[] playlist= new  int[n];
        for (int i = 0; i < n; i++){
            playlist[i]= scanner.nextInt();
        }

        Set<Integer> set  = new HashSet<>();
        int l= 0;
        int maxcomp= 0;

        for(int i= 0; i< n; i++){
            int music=playlist[i];
            while (set.contains(music)) {
                set.remove(playlist[l]);
                l++;
            }
        set.add(music);
        maxcomp = Math.max(maxcomp, i - l + 1);

        }
        System.out.println(maxcomp);
    }
}


