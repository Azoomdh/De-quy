import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class J02024 {
    
    private static Scanner sc = new Scanner(System.in);
    private static ArrayList<Integer> daySoCon= new ArrayList<>();
    private static ArrayList<Integer> daySo= new ArrayList<>();
    
    private static ArrayList< ArrayList<Integer> > listDaySoDuocChon= new ArrayList<>();

    private static ArrayList<Integer> cloneArl(ArrayList<Integer> listA1){
        ArrayList<Integer> listA2 = new ArrayList<>();

        for(Integer a1 : listA1){
            listA2.add(a1);
        }

        return listA2;
    }

    private static void sinhChuoi(Integer viTri){

        // System.out.println(daySoCon.toString());
        listDaySoDuocChon.add(cloneArl(daySoCon));

        for(int i=viTri; i<daySo.size(); i++){
            daySoCon.add(daySo.get(i));
            sinhChuoi(i+1);
            daySoCon.remove(daySoCon.size()-1);
        }
    }

    public static void main(String[] args) {
        daySoCon = new ArrayList<>();
        daySo = new ArrayList<>();
        
        Integer n = sc.nextInt();
        
        
        for(int i=0; i<n; i++){
            Integer temp = sc.nextInt();
            daySo.add(temp);
        }
        
        Collections.sort(daySo);
        
        sinhChuoi(0);

        for(ArrayList<Integer> daySoDuocChonTemp : listDaySoDuocChon){
            System.out.println(daySoDuocChonTemp.toString());
        }
    }

}