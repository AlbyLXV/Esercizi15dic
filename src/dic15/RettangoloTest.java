package dic15; 

public class RettangoloTest {

    public static void main(String[] args) {
       
        Rettangolo rettangolo1 = new Rettangolo();
        rettangolo1.impostaDimensioni(10, 4);

        System.out.println("--- PRIMO RETTANGOLO ---");
        rettangolo1.stampaArea();
        rettangolo1.disegna();

        System.out.println();

        
        Rettangolo rettangolo2 = new Rettangolo(5, 7);

        System.out.println("--- SECONDO RETTANGOLO ---");
        rettangolo2.stampaArea();
        rettangolo2.disegna();
    }
}