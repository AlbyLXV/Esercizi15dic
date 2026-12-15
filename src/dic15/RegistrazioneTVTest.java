package dic15;

import java.util.Scanner;

public class RegistrazioneTVTest {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        RegistrazioneTV miaRegistrazione = new RegistrazioneTV();
        boolean valido;

        System.out.println("=== PIANIFICAZIONE VIDEOREGISTRATORE ===");

        
        do {
            System.out.print("Inserisci il numero del canale (1-999): ");
            valido = miaRegistrazione.setCanale(input.nextInt());
        } while (!valido);

        
        do {
            System.out.print("Inserisci l'anno di inizio registrazione (2026-2027): ");
            valido = miaRegistrazione.setAnno(input.nextInt());
        } while (!valido);

       
        do {
            System.out.print("Inserisci il mese (1-12): ");
            valido = miaRegistrazione.setMese(input.nextInt());
        } while (!valido);

        
        do {
            System.out.print("Inserisci il giorno: ");
            valido = miaRegistrazione.setGiorno(input.nextInt());
        } while (!valido);

        
        do {
            System.out.print("Inserisci l'ora di inizio (0-23): ");
            valido = miaRegistrazione.setOra(input.nextInt());
        } while (!valido);

       
        do {
            System.out.print("Inserisci il minuto di inizio (0-59): ");
            valido = miaRegistrazione.setMinuto(input.nextInt());
        } while (!valido);

        
        do {
            System.out.print("Inserisci la durata in minuti (1-480): ");
            valido = miaRegistrazione.setDurata(input.nextInt());
        } while (!valido);

        
        miaRegistrazione.mostraRiepilogo();

        input.close();
        System.exit(0);
    }
}