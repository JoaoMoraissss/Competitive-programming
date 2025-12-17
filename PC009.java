import java.util.*;

public class PC009{
    public static void main(String[] args){
    Scanner scanner= new  Scanner(System.in);
    int x = scanner.nextInt(); // comprimento da estrada
    int n= scanner.nextInt(); // numero de semafaros
    TreeSet<Integer> semafaros = new TreeSet<>();
    TreeMap<Integer, Integer> comprimentos= new TreeMap<>();
    
    semafaros.add(0);
    semafaros.add(x);
    comprimentos.put(x,1);
    
    StringBuilder out = new StringBuilder();
    for (int i = 0; i <n; i++){
        int p= scanner.nextInt();
        int left = semafaros.lower(p);
        int right = semafaros.higher(p);
        semafaros.add(p);

        int oldComp = right - left;
        int oldCount = comprimentos.getOrDefault(oldComp, 0);
        if (oldCount > 0) {
            if (oldCount == 1) {
                comprimentos.remove(oldComp);
            }
            else {
                comprimentos.put(oldComp, oldCount - 1);
            }
        }
        int len1 = p - left;
        int len2 = right - p;
        comprimentos.put(len1, comprimentos.getOrDefault(len1, 0) + 1);
        comprimentos.put(len2, comprimentos.getOrDefault(len2, 0) + 1);
        out.append(comprimentos.lastKey()).append(" ");


    }
    System.out.println(out.toString());
    scanner.close();
}
}
